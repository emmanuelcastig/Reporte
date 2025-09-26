package co.com.pragma.usecase.reporte;

import co.com.pragma.model.reporte.Reporte;
import co.com.pragma.model.reporte.gateways.ReporteRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ReporteUseCase {

    private final ReporteRepository reporteRepository;

    public Mono<Void> crearReporte(Reporte reporte) {
        return reporteRepository.crearReporte(reporte);
    }
}
