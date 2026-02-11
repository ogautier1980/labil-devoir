package be.labil.restapp.services;

import be.labil.restapp.domain.dtos.DeliberationDto;
import be.labil.restapp.domain.dtos.EtudiantDto;

import java.util.List;

public interface IEtudiantService {

    EtudiantDto insert(EtudiantDto etudiantDto);

    List<EtudiantDto> list();

    EtudiantDto update(Long id, EtudiantDto etudiantDto);

    Boolean delete(Long id);

    DeliberationDto deliberer(Long etudiantId);

    List<DeliberationDto> delibererTous();
}
