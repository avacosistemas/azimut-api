package ar.com.avaco.azimut.repository;

import ar.com.avaco.azimut.domain.Foto;
import ar.com.avaco.fwk.core.component.repository.NJRepository;

public interface FotoRepository extends NJRepository<Long, Foto>, FotoRepositoryCustom {
}
