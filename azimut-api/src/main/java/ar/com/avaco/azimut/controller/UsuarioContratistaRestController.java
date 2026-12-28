package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.domain.filter.UsuarioContratistaFilter;
import ar.com.avaco.azimut.dto.UsuarioContratistaDTO;
import ar.com.avaco.azimut.dto.UsuarioContratistaPostPutDTO;
import ar.com.avaco.azimut.dto.filter.UsuarioContratistaFilterDTO;
import ar.com.avaco.azimut.epservice.UsuarioContratistaEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class UsuarioContratistaRestController extends AbstractDTORestController<UsuarioContratistaDTO, Long, UsuarioContratistaEPService> {

	@RequestMapping(value = "/usuarioContratista", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> listFilter(UsuarioContratistaFilterDTO usuarioContratistaFilterDTO) {
		PageDTO<UsuarioContratistaDTO> pageDTO = this.service.listFilterCount(new UsuarioContratistaFilter(usuarioContratistaFilterDTO), UsuarioContratistaDTO.class);
		return OKPAGE(pageDTO);
	}

	@RequestMapping(value = "/usuarioContratista", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody UsuarioContratistaPostPutDTO dto) throws BusinessException {
		this.service.create(dto);
		return OKDATA(true);
	}

	@RequestMapping(value = "/usuarioContratista", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody UsuarioContratistaPostPutDTO dto)
			throws BusinessException {
		this.service.update(dto.getId(), dto);
		return OKDATA(true);
	}

	@Override
	@RequestMapping(value = "/usuarioContratista/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "usuarioContratistaEPService")
	public void setService(UsuarioContratistaEPService usuarioContratistaEPService) {
		super.service = usuarioContratistaEPService;
	}

}
