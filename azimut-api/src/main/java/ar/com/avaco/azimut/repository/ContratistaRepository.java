package ar.com.avaco.azimut.repository;

import ar.com.avaco.azimut.domain.Contratista;
import ar.com.avaco.fwk.core.component.repository.NJRepository;

public interface ContratistaRepository extends NJRepository<Long, Contratista>, ContratistaRepositoryCustom {
}
