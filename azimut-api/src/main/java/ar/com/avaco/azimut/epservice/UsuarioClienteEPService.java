package ar.com.avaco.azimut.epservice;

import ar.com.avaco.azimut.dto.UsuarioClienteDTO;
import ar.com.avaco.azimut.dto.UsuarioClientePostPutDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPService;

public interface UsuarioClienteEPService extends CRUDEPService<Long, UsuarioClienteDTO> {

	void create(UsuarioClientePostPutDTO dto);

	void update(Long id, UsuarioClientePostPutDTO dto);

}