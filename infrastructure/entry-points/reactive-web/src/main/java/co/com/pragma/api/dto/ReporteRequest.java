package co.com.pragma.api.dto;

import co.com.pragma.model.reporte.consumer.BootcampResponse;
import lombok.Data;

import java.util.List;

@Data
public class ReporteRequest {
    private List<Long> idPersonas;
    private BootcampResponse bootcamp;
    private int cantidadCapacidades;
    private int cantidadTecnologias;
    private int cantidadPersonasInscritas;
}
