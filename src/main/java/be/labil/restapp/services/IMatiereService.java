package be.labil.restapp.services;

import be.labil.restapp.domain.dtos.MatiereDto;

import java.util.List;

public interface IMatiereService {

    MatiereDto insert(MatiereDto matiereDto);

    List<MatiereDto> list();

    MatiereDto update(Long id, MatiereDto matiereDto);

    Boolean delete(Long id);
}
