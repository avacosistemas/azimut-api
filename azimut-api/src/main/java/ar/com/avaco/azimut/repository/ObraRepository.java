package ar.com.avaco.azimut.repository;

import ar.com.avaco.fwk.core.component.repository.NJRepository;
import ar.com.avaco.azimut.domain.Obra;

public interface ObraRepository extends NJRepository<Long, Obra>, ObraRepositoryCustom {

}