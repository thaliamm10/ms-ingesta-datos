package pe.gob.senamhi.infrastructure.rest;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import pe.gob.senamhi.application.dto.VariableClimaticaRequestDto;
import pe.gob.senamhi.application.dto.VariableClimaticaResponseDto;
import pe.gob.senamhi.application.usecase.VariableClimaticaUseCase;

import java.util.List;

@RestController
@AllArgsConstructor
public class VariableClimaticoController {

    private final VariableClimaticaUseCase variableClimaticaUseCase;

    @PostMapping(path = "/create")
    public ResponseEntity<VariableClimaticaResponseDto> create(@RequestBody VariableClimaticaRequestDto requestDto) {
        return ResponseEntity.ok(variableClimaticaUseCase.create(requestDto));
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<VariableClimaticaResponseDto>> list() {
        return ResponseEntity.ok(variableClimaticaUseCase.list());
    }
}
