package be.labil.restapp.services;

import be.labil.restapp.domain.dtos.NoteDto;

import java.util.List;

public interface INoteService {

    NoteDto insert(NoteDto noteDto);

    List<NoteDto> list();

    NoteDto update(Long id, NoteDto noteDto);

    Boolean delete(Long id);

    List<NoteDto> listByEtudiant(Long etudiantId);
}
