package ar.com.avaco.azimut.repository;

import ar.com.avaco.azimut.domain.UsuarioAzimut;
import ar.com.avaco.fwk.core.component.repository.NJRepository;

public interface UsuarioAzimutRepository extends NJRepository<Long, UsuarioAzimut>, UsuarioAzimutRepositoryCustom {
}
