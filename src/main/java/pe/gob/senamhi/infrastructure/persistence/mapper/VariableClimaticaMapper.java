package pe.gob.senamhi.infrastructure.persistence.mapper;

import org.mapstruct.Mapper;
import pe.gob.senamhi.domain.model.VariableClimatica;
import pe.gob.senamhi.infrastructure.persistence.entity.VariableClimaticoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface VariableClimaticaMapper {

    VariableClimaticoEntity toEntity(VariableClimatica request);
    VariableClimatica toDomain(VariableClimaticoEntity saved);
}
