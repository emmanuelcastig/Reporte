package co.com.pragma.api;

import co.com.pragma.api.dto.ReporteRequest;
import co.com.pragma.api.mapper.ReporteMapper;
import co.com.pragma.model.reporte.Reporte;
import co.com.pragma.usecase.reporte.ReporteUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {
    private final ReporteUseCase reporteUseCase;
    private final ReporteMapper reporteMapper;

    public Mono<ServerResponse> crearReporte(ServerRequest serverRequest) {
        log.info("Creando Reporte");
        return serverRequest.bodyToMono(ReporteRequest.class)
                .map(reporteMapper::toDomain)
                .flatMap(reporteUseCase::crearReporte)
                .then(ServerResponse.status(201).build())
                .onErrorResume(IllegalArgumentException.class, e ->
                        ServerResponse.badRequest().bodyValue(e.getMessage())
                );
    }

    public Mono<ServerResponse> obtenerBootcampConMasPersonas(ServerRequest serverRequest) {
        log.info("Obteniendo Bootcamp(s) con más personas");
        return reporteUseCase.obtenerBootcampConMasPersonas()
                .map(reporteMapper::toResponse)
                .collectList()
                .flatMap(lista -> {
                    if (lista.isEmpty()) {
                        return ServerResponse.noContent().build();
                    } else {
                        return ServerResponse.ok().bodyValue(lista);
                    }
                })
                .onErrorResume(IllegalArgumentException.class, e ->
                        ServerResponse.badRequest().bodyValue(e.getMessage())
                );
    }
}

