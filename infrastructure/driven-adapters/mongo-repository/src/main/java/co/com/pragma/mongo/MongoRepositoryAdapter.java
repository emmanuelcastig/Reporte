package co.com.pragma.mongo;

import co.com.pragma.model.reporte.Reporte;
import co.com.pragma.model.reporte.gateways.ReporteRepository;
import co.com.pragma.mongo.entity.ReporteEntity;
import co.com.pragma.mongo.helper.AdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class MongoRepositoryAdapter extends AdapterOperations<Reporte, ReporteEntity, String, MongoDBRepository>
 implements ReporteRepository
{

    public MongoRepositoryAdapter(MongoDBRepository repository, ObjectMapper mapper) {

        super(repository, mapper, d -> mapper.map(d, Reporte.class));
    }

    @Override
    public Mono<Void> crearReporte(Reporte reporte) {
        return repository.save(toData(reporte)).then();
    }

    @Override
    public Flux<Reporte> obtenerBootcampConMasPersonas() {
        return repository.findAll()
                .map(ReporteEntity::getCantidadPersonasInscritas)
                .collectList()
                .map(list -> list.stream().max(Integer::compare).orElse(0))
                .flatMapMany(max -> repository.findByCantidadPersonasInscritas(max))
                .map(this::toEntity);
    }
}
