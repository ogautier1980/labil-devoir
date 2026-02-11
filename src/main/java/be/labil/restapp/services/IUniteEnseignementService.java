package be.labil.restapp.services;

import be.labil.restapp.domain.dtos.UniteEnseignementDto;

import java.util.List;

public interface IUniteEnseignementService {

    UniteEnseignementDto insert(UniteEnseignementDto ueDto);

    List<UniteEnseignementDto> list();

    UniteEnseignementDto update(Long id, UniteEnseignementDto ueDto);

    Boolean delete(Long id);
}
