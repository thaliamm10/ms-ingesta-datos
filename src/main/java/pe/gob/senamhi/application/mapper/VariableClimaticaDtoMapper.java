package pe.gob.senamhi.application.mapper;

import org.mapstruct.Mapper;
import pe.gob.senamhi.application.dto.VariableClimaticaRequestDto;
import pe.gob.senamhi.application.dto.VariableClimaticaResponseDto;
import pe.gob.senamhi.domain.model.VariableClimatica;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface VariableClimaticaDtoMapper {
    VariableClimatica toDomain(VariableClimaticaRequestDto requestDto);
    VariableClimaticaResponseDto toResponseDto(VariableClimatica saved);
}
