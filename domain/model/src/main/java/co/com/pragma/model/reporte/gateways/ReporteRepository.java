package co.com.pragma.model.reporte.gateways;

import co.com.pragma.model.reporte.Reporte;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ReporteRepository {
    Mono<Void> crearReporte(Reporte reporte);
    Flux<Reporte> obtenerBootcampConMasPersonas();
}
