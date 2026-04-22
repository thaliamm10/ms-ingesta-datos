package pe.gob.senamhi.infrastructure.persistence.adapter;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import pe.gob.senamhi.domain.model.VariableClimatica;
import pe.gob.senamhi.domain.repository.VariableClimaticaRepositoryPort;
import pe.gob.senamhi.infrastructure.persistence.entity.VariableClimaticoEntity;
import pe.gob.senamhi.infrastructure.persistence.mapper.VariableClimaticaMapper;
import pe.gob.senamhi.infrastructure.persistence.repository.VariableClimaticaRepository;

import java.util.List;

@Component
@AllArgsConstructor
public class VariableClimaticaAdapter implements VariableClimaticaRepositoryPort {

    private final VariableClimaticaRepository variableClimaticaRepository;
    private final VariableClimaticaMapper variableClimaticaMapper;

    @Override
    public VariableClimatica save(VariableClimatica request) {
        VariableClimaticoEntity entity = variableClimaticaMapper.toEntity(request);
        VariableClimaticoEntity saved = variableClimaticaRepository.save(entity);
        return variableClimaticaMapper.toDomain(saved);
    }

    @Override
    public List<VariableClimatica> findAll() {
        return variableClimaticaRepository
                .findAll()
                .stream()
                .map(variableClimaticaMapper::toDomain)
                .toList();
    }
}
