package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.domain.filter.UsuarioClienteFilter;
import ar.com.avaco.azimut.dto.UsuarioClienteDTO;
import ar.com.avaco.azimut.dto.UsuarioClientePostPutDTO;
import ar.com.avaco.azimut.dto.filter.UsuarioClienteFilterDTO;
import ar.com.avaco.azimut.epservice.UsuarioClienteEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class UsuarioClienteRestController extends AbstractDTORestController<UsuarioClienteDTO, Long, UsuarioClienteEPService> {

	@RequestMapping(value = "/usuarioCliente", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> listFilter(UsuarioClienteFilterDTO usuarioClienteFilterDTO) {
		PageDTO<UsuarioClienteDTO> pageDTO = this.service.listFilterCount(new UsuarioClienteFilter(usuarioClienteFilterDTO), UsuarioClienteDTO.class);
		return OKPAGE(pageDTO);
	}

	@RequestMapping(value = "/usuarioCliente", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody UsuarioClientePostPutDTO dto) throws BusinessException {
		this.service.create(dto);
		return OKDATA(true);
	}

	@RequestMapping(value = "/usuarioCliente", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody UsuarioClientePostPutDTO dto)
			throws BusinessException {
		this.service.update(dto.getId(), dto);
		return OKDATA(true);
	}

	@Override
	@RequestMapping(value = "/usuarioCliente/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "usuarioClienteEPService")
	public void setService(UsuarioClienteEPService usuarioClienteEPService) {
		super.service = usuarioClienteEPService;
	}

}