package be.labil.restapp.services.impl;

import be.labil.restapp.domain.dtos.NoteDto;
import be.labil.restapp.domain.entities.Etudiant;
import be.labil.restapp.domain.entities.Matiere;
import be.labil.restapp.domain.entities.Note;
import be.labil.restapp.domain.mappers.INoteMapper;
import be.labil.restapp.exceptions.EntityNotFoundException;
import be.labil.restapp.repositories.IEtudiantRepository;
import be.labil.restapp.repositories.IMatiereRepository;
import be.labil.restapp.repositories.INoteRepository;
import be.labil.restapp.services.INoteService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class NoteServiceImpl implements INoteService {

    private static final String ETUDIANT_INCONNU = "Etudiant inconnu";
    private static final String MATIERE_INCONNUE = "Matière inconnue";
    private static final String NOTE_INCONNUE = "Note inconnue";

    private final INoteRepository noteRepository;
    private final IEtudiantRepository etudiantRepository;
    private final IMatiereRepository matiereRepository;
    private final INoteMapper noteMapper;

    @Override
    public NoteDto insert(NoteDto noteDto) {
        Note note = new Note();
        note.setValeur(noteDto.getValeur());

        Etudiant etudiant = etudiantRepository.findById(noteDto.getEtudiantId())
                .orElseThrow(() -> new EntityNotFoundException(ETUDIANT_INCONNU));
        note.setEtudiant(etudiant);

        Matiere matiere = matiereRepository.findById(noteDto.getMatiereId())
                .orElseThrow(() -> new EntityNotFoundException(MATIERE_INCONNUE));
        note.setMatiere(matiere);

        Note saved = noteRepository.save(note);
        log.info("Création de la note {} effectuée avec succès", saved.getId());
        return noteMapper.toDto(saved);
    }

    @Override
    public List<NoteDto> list() {
        return noteMapper.toDtoList(noteRepository.findAll());
    }

    @Override
    public NoteDto update(Long id, NoteDto noteDto) {
        return noteRepository.findById(id)
                .map(note -> {
                    note.setValeur(noteDto.getValeur());

                    if (noteDto.getEtudiantId() != null) {
                        Etudiant etudiant = etudiantRepository.findById(noteDto.getEtudiantId())
                                .orElseThrow(() -> new EntityNotFoundException(ETUDIANT_INCONNU));
                        note.setEtudiant(etudiant);
                    }

                    if (noteDto.getMatiereId() != null) {
                        Matiere matiere = matiereRepository.findById(noteDto.getMatiereId())
                                .orElseThrow(() -> new EntityNotFoundException(MATIERE_INCONNUE));
                        note.setMatiere(matiere);
                    }

                    Note updated = noteRepository.save(note);
                    log.info("Mise à jour de la note {} effectuée avec succès", id);
                    return noteMapper.toDto(updated);
                }).orElseThrow(() -> new EntityNotFoundException(NOTE_INCONNUE));
    }

    @Override
    public Boolean delete(Long id) {
        if (!noteRepository.existsById(id)) {
            log.warn("Tentative de suppression d'une note inexistante: {}", id);
            return false;
        }
        noteRepository.deleteById(id);
        log.info("Suppression de la note {} effectuée avec succès", id);
        return true;
    }

    @Override
    public List<NoteDto> listByEtudiant(Long etudiantId) {
        return noteMapper.toDtoList(noteRepository.findByEtudiantId(etudiantId));
    }
}
