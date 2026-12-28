package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.dto.ObservacionDTO;
import ar.com.avaco.azimut.dto.filter.ObservacionFilterDTO;
import ar.com.avaco.azimut.domain.filter.ObservacionFilter;
import ar.com.avaco.azimut.epservice.ObservacionEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class ObservacionRestController extends AbstractDTORestController<ObservacionDTO, Long, ObservacionEPService> {

	@RequestMapping(value = "/observacion", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> list(ObservacionFilterDTO filterDTO) {
		PageDTO<ObservacionDTO> page = this.service.listFilterCount(new ObservacionFilter(filterDTO), ObservacionDTO.class);
		return OKPAGE(page);
	}

	@RequestMapping(value = "/observacion/obra/{obraId}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> listByObraAndEstadosSeguimiento(@PathVariable Long obraId) {
		return OKDATA(this.service.listByObraIdAndEstadosSeguimiento(obraId));
	}

	@Override
	@RequestMapping(value = "/observacion", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody ObservacionDTO dto) throws BusinessException {
		return super.create(dto);
	}

	@Override
	@RequestMapping(value = "/observacion/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@PathVariable Long id, @RequestBody ObservacionDTO dto)
			throws BusinessException {
		return super.update(id, dto);
	}

	@RequestMapping(value = "/observacion", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody ObservacionDTO dto) throws BusinessException {
		this.service.update(dto);
		return OKDATA(true);
	}

	@Override
	@RequestMapping(value = "/observacion/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "observacionEPService")
	public void setService(ObservacionEPService observacionEPService) {
		super.service = observacionEPService;
	}

}
