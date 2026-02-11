package be.labil.restapp.domain.mappers;

import be.labil.restapp.domain.dtos.NoteDto;
import be.labil.restapp.domain.entities.Note;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface INoteMapper extends IGenericMapper<NoteDto, Note> {

    @Override
    @Mapping(source = "etudiant.id", target = "etudiantId")
    @Mapping(source = "matiere.id", target = "matiereId")
    NoteDto toDto(Note entity);

    @Override
    @Mapping(source = "etudiantId", target = "etudiant.id")
    @Mapping(source = "matiereId", target = "matiere.id")
    Note toEntity(NoteDto dto);
}
