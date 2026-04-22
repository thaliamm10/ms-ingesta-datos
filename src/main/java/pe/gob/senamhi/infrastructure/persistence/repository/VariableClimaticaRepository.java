package pe.gob.senamhi.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.gob.senamhi.infrastructure.persistence.entity.VariableClimaticoEntity;

public interface VariableClimaticaRepository extends JpaRepository<VariableClimaticoEntity, Long> {
}
