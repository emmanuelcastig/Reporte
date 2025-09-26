package co.com.pragma.api.dto;

import co.com.pragma.model.reporte.consumer.BootcampResponse;
import lombok.Data;

@Data
public class ReporteResponse {
    private String nombre;
    private String correo;
    private BootcampResponse bootcamp;
    private int cantidadCapacidades;
    private int cantidadTecnologias;
    private int cantidadPersonasInscritas;
}
