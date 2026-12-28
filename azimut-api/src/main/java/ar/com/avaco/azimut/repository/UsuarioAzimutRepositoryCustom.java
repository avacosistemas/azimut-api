package ar.com.avaco.azimut.repository;

import java.util.List;

import ar.com.avaco.azimut.domain.UsuarioAzimut;
import ar.com.avaco.azimut.domain.filter.UsuarioAzimutFilter;

public interface UsuarioAzimutRepositoryCustom {
	List<UsuarioAzimut> listByPermission(UsuarioAzimutFilter filter);
	long countByPermission(UsuarioAzimutFilter filter);
}
