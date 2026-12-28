package ar.com.avaco.azimut.epservice;

import ar.com.avaco.azimut.dto.UsuarioContratistaDTO;
import ar.com.avaco.azimut.dto.UsuarioContratistaPostPutDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPService;

public interface UsuarioContratistaEPService extends CRUDEPService<Long, UsuarioContratistaDTO> {

	void create(UsuarioContratistaPostPutDTO dto);

	void update(Long id, UsuarioContratistaPostPutDTO dto);

}