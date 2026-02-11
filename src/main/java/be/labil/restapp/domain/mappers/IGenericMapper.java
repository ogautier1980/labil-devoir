package be.labil.restapp.domain.mappers;

import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;
import java.util.Set;

public interface IGenericMapper<D, E> {

    E toEntity(D dto);

    D toDto(E entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    E partialUpdate(D dto, @MappingTarget E entity);

    Set<E> toEntity(Set<D> dtos);

    Set<D> toDto(Set<E> entities);

    List<D> toDtoList(List<E> entities);

    List<E> toEntityList(List<D> dtos);
}
