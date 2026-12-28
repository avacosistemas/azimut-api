package ar.com.avaco.azimut.service;

import java.util.List;

import ar.com.avaco.azimut.domain.UsuarioAzimut;
import ar.com.avaco.azimut.domain.filter.UsuarioAzimutFilter;
import ar.com.avaco.fwk.core.component.service.NJService;

public interface UsuarioAzimutService extends NJService<Long, UsuarioAzimut>, UsuarioGeneralService<UsuarioAzimut> {
	List<UsuarioAzimut> listByPermission(UsuarioAzimutFilter filter);
	long countByPermission(UsuarioAzimutFilter filter);
}
