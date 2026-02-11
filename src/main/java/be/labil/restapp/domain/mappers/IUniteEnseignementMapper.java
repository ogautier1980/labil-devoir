package be.labil.restapp.domain.mappers;

import be.labil.restapp.domain.dtos.UniteEnseignementDto;
import be.labil.restapp.domain.entities.UniteEnseignement;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface IUniteEnseignementMapper extends IGenericMapper<UniteEnseignementDto, UniteEnseignement> {
}
