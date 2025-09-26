package co.com.pragma.mongo;

import co.com.pragma.mongo.entity.ReporteEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import reactor.core.publisher.Flux;

public interface MongoDBRepository extends ReactiveMongoRepository<ReporteEntity, String>, ReactiveQueryByExampleExecutor<ReporteEntity> {
    Flux<ReporteEntity> findByCantidadPersonasInscritas(int cantidadPersonasInscritas);
}
