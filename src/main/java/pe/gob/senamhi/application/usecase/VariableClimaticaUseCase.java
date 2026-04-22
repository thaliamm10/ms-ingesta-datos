package pe.gob.senamhi.application.usecase;

import pe.gob.senamhi.application.dto.VariableClimaticaRequestDto;
import pe.gob.senamhi.application.dto.VariableClimaticaResponseDto;

import java.util.List;

public interface VariableClimaticaUseCase {
    VariableClimaticaResponseDto create(VariableClimaticaRequestDto requestDto);
    List<VariableClimaticaResponseDto> list();
}
