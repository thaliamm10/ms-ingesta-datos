package pe.gob.senamhi.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "VARIABLES_CLIMATICAS")
public class VariableClimaticoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "variable_climatico_secuencia_seq")
    @SequenceGenerator(
            name = "variable_climatico_secuencia_seq",
            sequenceName = "variable_climatico_secuencia_seq",
            allocationSize = 1
    )
    private Long id;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "unidadMedida")
    private String unidadMedida;
}
