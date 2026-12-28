package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.domain.filter.UsuarioAzimutFilter;
import ar.com.avaco.azimut.dto.UsuarioAzimutDTO;
import ar.com.avaco.azimut.dto.UsuarioAzimutPostPutDTO;
import ar.com.avaco.azimut.dto.filter.UsuarioAzimutFilterDTO;
import ar.com.avaco.azimut.epservice.UsuarioAzimutEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class UsuarioAzimutRestController extends AbstractDTORestController<UsuarioAzimutDTO, Long, UsuarioAzimutEPService> {

	@RequestMapping(value = "/usuarioAzimut", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> list(UsuarioAzimutFilterDTO filterDTO) {
		UsuarioAzimutFilter filter = new UsuarioAzimutFilter(filterDTO);
		PageDTO<UsuarioAzimutDTO> usuarios = StringUtils.isNotBlank(filterDTO.getPermiso())
				? this.service.listFilterByPermission(filter)
				: this.service.listFilterCount(filter, UsuarioAzimutDTO.class);
		return OKPAGE(usuarios);
	}

	@RequestMapping(value = "/usuarioAzimut", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody UsuarioAzimutPostPutDTO dto) throws BusinessException {
		this.service.create(dto);
		return OKDATA(true);
	}

	@RequestMapping(value = "/usuarioAzimut", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody UsuarioAzimutPostPutDTO dto) throws BusinessException {
		this.service.update(dto.getId(), dto);
		return OKDATA(true);
	}

	@RequestMapping(value = "/usuarioAzimut/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "usuarioAzimutEPService")
	public void setService(UsuarioAzimutEPService service) {
		super.service = service;
	}
}
