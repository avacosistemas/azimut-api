package ar.com.avaco.azimut.repository;

import ar.com.avaco.fwk.core.component.repository.NJRepository;
import ar.com.avaco.azimut.domain.Observacion;

public interface ObservacionRepository extends NJRepository<Long, Observacion>, ObservacionRepositoryCustom {

}