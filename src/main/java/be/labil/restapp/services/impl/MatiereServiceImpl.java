package be.labil.restapp.services.impl;

import be.labil.restapp.domain.dtos.MatiereDto;
import be.labil.restapp.domain.entities.Matiere;
import be.labil.restapp.domain.entities.UniteEnseignement;
import be.labil.restapp.domain.mappers.IMatiereMapper;
import be.labil.restapp.exceptions.EntityNotFoundException;
import be.labil.restapp.repositories.IMatiereRepository;
import be.labil.restapp.repositories.IUniteEnseignementRepository;
import be.labil.restapp.services.IMatiereService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class MatiereServiceImpl implements IMatiereService {

    private static final String UE_INCONNUE = "UE inconnue";
    private static final String MATIERE_INCONNUE = "Matière inconnue";

    private final IMatiereRepository matiereRepository;
    private final IUniteEnseignementRepository ueRepository;
    private final IMatiereMapper matiereMapper;

    @Override
    public MatiereDto insert(MatiereDto matiereDto) {
        Matiere matiere = matiereMapper.toEntity(matiereDto);

        if (matiereDto.getUniteEnseignementId() != null) {
            UniteEnseignement ue = ueRepository.findById(matiereDto.getUniteEnseignementId())
                    .orElseThrow(() -> new EntityNotFoundException(UE_INCONNUE));
            matiere.setUniteEnseignement(ue);
        }

        Matiere saved = matiereRepository.save(matiere);
        log.info("Création de la matière {} effectuée avec succès", saved.getCode());
        return matiereMapper.toDto(saved);
    }

    @Override
    public List<MatiereDto> list() {
        return matiereMapper.toDtoList(matiereRepository.findAll());
    }

    @Override
    public MatiereDto update(Long id, MatiereDto matiereDto) {
        return matiereRepository.findById(id)
                .map(matiere -> {
                    matiere.setCode(matiereDto.getCode());
                    matiere.setNom(matiereDto.getNom());
                    matiere.setCredits(matiereDto.getCredits());

                    if (matiereDto.getUniteEnseignementId() != null) {
                        UniteEnseignement ue = ueRepository.findById(matiereDto.getUniteEnseignementId())
                                .orElseThrow(() -> new EntityNotFoundException(UE_INCONNUE));
                        matiere.setUniteEnseignement(ue);
                    }

                    Matiere updated = matiereRepository.save(matiere);
                    log.info("Mise à jour de la matière {} effectuée avec succès", matiereDto.getCode());
                    return matiereMapper.toDto(updated);
                }).orElseThrow(() -> new EntityNotFoundException(MATIERE_INCONNUE));
    }

    @Override
    public Boolean delete(Long id) {
        if (!matiereRepository.existsById(id)) {
            log.warn("Tentative de suppression d'une matière inexistante: {}", id);
            return false;
        }
        matiereRepository.deleteById(id);
        log.info("Suppression de la matière {} effectuée avec succès", id);
        return true;
    }
}
