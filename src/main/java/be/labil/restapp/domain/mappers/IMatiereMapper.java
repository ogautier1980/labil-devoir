package be.labil.restapp.domain.mappers;

import be.labil.restapp.domain.dtos.MatiereDto;
import be.labil.restapp.domain.entities.Matiere;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface IMatiereMapper extends IGenericMapper<MatiereDto, Matiere> {

    @Override
    @Mapping(source = "uniteEnseignement.id", target = "uniteEnseignementId")
    MatiereDto toDto(Matiere entity);

    @Override
    @Mapping(source = "uniteEnseignementId", target = "uniteEnseignement.id")
    Matiere toEntity(MatiereDto dto);
}
