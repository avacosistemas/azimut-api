package ar.com.avaco.azimut.epservice;

import ar.com.avaco.azimut.dto.UsuarioAzimutDTO;
import ar.com.avaco.azimut.dto.UsuarioAzimutPostPutDTO;
import ar.com.avaco.azimut.domain.filter.UsuarioAzimutFilter;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPService;

public interface UsuarioAzimutEPService extends CRUDEPService<Long, UsuarioAzimutDTO> {
	void create(UsuarioAzimutPostPutDTO dto);
	void update(Long id, UsuarioAzimutPostPutDTO dto);
	PageDTO<UsuarioAzimutDTO> listFilterByPermission(UsuarioAzimutFilter filter);
}
