package be.labil.restapp.services.impl;

import be.labil.restapp.domain.dtos.DeliberationDto;
import be.labil.restapp.domain.dtos.EtudiantDto;
import be.labil.restapp.domain.entities.Etudiant;
import be.labil.restapp.domain.entities.Note;
import be.labil.restapp.domain.mappers.IEtudiantMapper;
import be.labil.restapp.exceptions.EntityNotFoundException;
import be.labil.restapp.repositories.IEtudiantRepository;
import be.labil.restapp.repositories.INoteRepository;
import be.labil.restapp.services.IEtudiantService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class EtudiantServiceImpl implements IEtudiantService {

    private static final double SEUIL_REUSSITE = 10.0;
    private static final double PRECISION_ARRONDI = 100.0;
    private static final String REUSSITE = "REUSSITE";
    private static final String ECHEC = "ECHEC";
    private static final String ETUDIANT_INCONNU = "Etudiant inconnu";

    private final IEtudiantRepository etudiantRepository;
    private final INoteRepository noteRepository;
    private final IEtudiantMapper etudiantMapper;

    @Override
    public EtudiantDto insert(EtudiantDto etudiantDto) {
        Etudiant etudiant = etudiantMapper.toEntity(etudiantDto);
        Etudiant saved = etudiantRepository.save(etudiant);
        log.info("Création de l'étudiant {} effectuée avec succès", saved.getMatricule());
        return etudiantMapper.toDto(saved);
    }

    @Override
    public List<EtudiantDto> list() {
        return etudiantMapper.toDtoList(etudiantRepository.findAll());
    }

    @Override
    public EtudiantDto update(Long id, EtudiantDto etudiantDto) {
        return etudiantRepository.findById(id)
                .map(e -> {
                    e.setNom(etudiantDto.getNom());
                    e.setPrenom(etudiantDto.getPrenom());
                    e.setMatricule(etudiantDto.getMatricule());
                    e.setMasterType(etudiantDto.getMasterType());
                    Etudiant updatedEtudiant = etudiantRepository.save(e);
                    log.info("Mise à jour de l'étudiant {} effectuée avec succès", etudiantDto.getMatricule());
                    return etudiantMapper.toDto(updatedEtudiant);
                }).orElseThrow(() -> new EntityNotFoundException(ETUDIANT_INCONNU));
    }

    @Override
    public Boolean delete(Long id) {
        if (!etudiantRepository.existsById(id)) {
            log.warn("Tentative de suppression d'un étudiant inexistant: {}", id);
            return false;
        }
        etudiantRepository.deleteById(id);
        log.info("Suppression de l'étudiant {} effectuée avec succès", id);
        return true;
    }

    @Override
    public DeliberationDto deliberer(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new EntityNotFoundException(ETUDIANT_INCONNU));

        List<Note> notes = noteRepository.findByEtudiantId(etudiantId);

        double sommeNotesPonderees = 0;
        int totalCredits = 0;

        for (Note note : notes) {
            int credits = note.getMatiere().getCredits();
            sommeNotesPonderees += note.getValeur() * credits;
            totalCredits += credits;
        }

        double moyenne = totalCredits > 0 ? sommeNotesPonderees / totalCredits : 0;
        String resultat = moyenne >= SEUIL_REUSSITE ? REUSSITE : ECHEC;

        log.info("Délibération de l'étudiant {} : moyenne = {}, résultat = {}",
                etudiant.getMatricule(), moyenne, resultat);

        return new DeliberationDto(
                etudiant.getId(),
                etudiant.getMatricule(),
                etudiant.getNom(),
                etudiant.getPrenom(),
                Math.round(moyenne * PRECISION_ARRONDI) / PRECISION_ARRONDI,
                resultat
        );
    }

    @Override
    public List<DeliberationDto> delibererTous() {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        List<DeliberationDto> deliberations = new ArrayList<>();

        for (Etudiant etudiant : etudiants) {
            deliberations.add(deliberer(etudiant.getId()));
        }

        return deliberations;
    }
}
