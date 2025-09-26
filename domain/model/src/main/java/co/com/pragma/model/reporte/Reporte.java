package co.com.pragma.model.reporte;

import co.com.pragma.model.reporte.consumer.BootcampResponse;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Reporte {
    private String id;
    private String nombre;
    private String correo;
    private BootcampResponse bootcamp;
    private int cantidadCapacidades;
    private int cantidadTecnologias;
    private int cantidadPersonasInscritas;
}
