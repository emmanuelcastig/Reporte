package co.com.pragma.mongo.entity;

import co.com.pragma.model.reporte.consumer.BootcampResponse;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Document(collection = "reportes_bootcamp")
public class ReporteEntity {
    @Id
    private String id;
    private String nombre;
    private String correo;
    private BootcampResponse bootcamp;
    private int cantidadCapacidades;
    private int cantidadTecnologias;
    private int cantidadPersonasInscritas;
}