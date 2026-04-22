package pe.gob.senamhi.domain.repository;

import pe.gob.senamhi.domain.model.VariableClimatica;

import java.util.List;

public interface VariableClimaticaRepositoryPort {
    VariableClimatica save(VariableClimatica request);
    List<VariableClimatica> findAll();
}
