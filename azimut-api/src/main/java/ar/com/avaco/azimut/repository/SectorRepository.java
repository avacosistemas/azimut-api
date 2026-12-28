package ar.com.avaco.azimut.repository;

import ar.com.avaco.fwk.core.component.repository.NJRepository;
import ar.com.avaco.azimut.domain.Sector;

public interface SectorRepository extends NJRepository<Long, Sector>, SectorRepositoryCustom {

}