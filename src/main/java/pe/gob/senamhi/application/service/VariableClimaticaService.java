package pe.gob.senamhi.application.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import pe.gob.senamhi.application.dto.VariableClimaticaRequestDto;
import pe.gob.senamhi.application.dto.VariableClimaticaResponseDto;
import pe.gob.senamhi.application.mapper.VariableClimaticaDtoMapper;
import pe.gob.senamhi.application.usecase.VariableClimaticaUseCase;
import pe.gob.senamhi.domain.model.VariableClimatica;
import pe.gob.senamhi.domain.repository.VariableClimaticaRepositoryPort;

import java.util.List;

@Component
@AllArgsConstructor
public class VariableClimaticaService implements VariableClimaticaUseCase {

    private final VariableClimaticaRepositoryPort variableClimaticaRepositoryPort;
    private final VariableClimaticaDtoMapper variableClimaticaDtoMapper;

    @Override
    public VariableClimaticaResponseDto create(VariableClimaticaRequestDto requestDto) {
        VariableClimatica variableClimatica = variableClimaticaDtoMapper
                .toDomain(requestDto);
        VariableClimatica saved = variableClimaticaRepositoryPort.save(variableClimatica);
        return variableClimaticaDtoMapper.toResponseDto(saved);
    }

    @Override
    public List<VariableClimaticaResponseDto> list() {
        return variableClimaticaRepositoryPort
                .findAll()
                .stream()
                .map(variableClimaticaDtoMapper::toResponseDto)
                .toList();
    }
}
