package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.domain.filter.ObraFilter;
import ar.com.avaco.azimut.dto.ObraDTO;
import ar.com.avaco.azimut.dto.ObraListadoDTO;
import ar.com.avaco.azimut.dto.ObraPostPutDTO;
import ar.com.avaco.azimut.dto.filter.ObraFilterDTO;
import ar.com.avaco.azimut.epservice.ObraEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class ObraRestController extends AbstractDTORestController<ObraDTO, Long, ObraEPService> {

	@RequestMapping(value = "/obra", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> list(ObraFilterDTO obraFilterDTO) {
		PageDTO<ObraListadoDTO> pageDTO = this.service.listFilterCountWithNiveles(new ObraFilter(obraFilterDTO));
		return OKPAGE(pageDTO);
	}

	@RequestMapping(value = "/obra/activas", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> listActivas() {
		return OKDATA(this.service.listAllActivasOrdenadasPorNombre());
	}

	@RequestMapping(value = "/obra", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody ObraPostPutDTO dto) throws BusinessException {
		this.service.create(dto);
		return OKDATA(true);
	}

	@RequestMapping(value = "/obra", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody ObraPostPutDTO dto)
			throws BusinessException {
		this.service.update(dto.getId(), dto);
		return OKDATA(true);
	}

	@Override
	@RequestMapping(value = "/obra/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "obraEPService")
	public void setService(ObraEPService obraEPService) {
		super.service = obraEPService;
	}

}
