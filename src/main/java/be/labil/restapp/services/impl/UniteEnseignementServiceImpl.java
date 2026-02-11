package be.labil.restapp.services.impl;

import be.labil.restapp.domain.dtos.UniteEnseignementDto;
import be.labil.restapp.domain.entities.UniteEnseignement;
import be.labil.restapp.domain.mappers.IUniteEnseignementMapper;
import be.labil.restapp.exceptions.EntityNotFoundException;
import be.labil.restapp.repositories.IUniteEnseignementRepository;
import be.labil.restapp.services.IUniteEnseignementService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class UniteEnseignementServiceImpl implements IUniteEnseignementService {

    private static final String UE_INCONNUE = "Unité d'enseignement inconnue";

    private final IUniteEnseignementRepository ueRepository;
    private final IUniteEnseignementMapper ueMapper;

    @Override
    public UniteEnseignementDto insert(UniteEnseignementDto ueDto) {
        UniteEnseignement ue = ueMapper.toEntity(ueDto);
        UniteEnseignement saved = ueRepository.save(ue);
        log.info("Création de l'UE {} effectuée avec succès", saved.getCode());
        return ueMapper.toDto(saved);
    }

    @Override
    public List<UniteEnseignementDto> list() {
        return ueMapper.toDtoList(ueRepository.findAll());
    }

    @Override
    public UniteEnseignementDto update(Long id, UniteEnseignementDto ueDto) {
        return ueRepository.findById(id)
                .map(ue -> {
                    ue.setCode(ueDto.getCode());
                    ue.setNom(ueDto.getNom());
                    UniteEnseignement updated = ueRepository.save(ue);
                    log.info("Mise à jour de l'UE {} effectuée avec succès", ueDto.getCode());
                    return ueMapper.toDto(updated);
                }).orElseThrow(() -> new EntityNotFoundException(UE_INCONNUE));
    }

    @Override
    public Boolean delete(Long id) {
        if (!ueRepository.existsById(id)) {
            log.warn("Tentative de suppression d'une UE inexistante: {}", id);
            return false;
        }
        ueRepository.deleteById(id);
        log.info("Suppression de l'UE {} effectuée avec succès", id);
        return true;
    }
}
