package co.com.pragma.api.mapper;

import co.com.pragma.api.dto.ReporteRequest;
import co.com.pragma.api.dto.ReporteResponse;
import co.com.pragma.model.reporte.Reporte;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReporteMapper {
    Reporte toDomain(ReporteRequest request);
    ReporteResponse toResponse(Reporte reporte);
}
