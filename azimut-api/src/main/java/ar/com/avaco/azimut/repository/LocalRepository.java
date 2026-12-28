package ar.com.avaco.azimut.repository;

import ar.com.avaco.azimut.domain.Local;
import ar.com.avaco.fwk.core.component.repository.NJRepository;

public interface LocalRepository extends NJRepository<Long, Local>, LocalRepositoryCustom {
}
