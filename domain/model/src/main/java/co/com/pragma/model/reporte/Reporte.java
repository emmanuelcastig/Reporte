package co.com.pragma.model.reporte;
import co.com.pragma.model.reporte.consumer.BootcampResponse;
import co.com.pragma.model.reporte.consumer.Persona;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Reporte {
    private String id;
    private List<Long> idPersonas;
    private BootcampResponse bootcamp;
    private int cantidadCapacidades;
    private int cantidadTecnologias;
    private int cantidadPersonasInscritas;
}
