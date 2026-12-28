package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.dto.VisitaDTO;
import ar.com.avaco.azimut.dto.filter.VisitaFilterDTO;
import ar.com.avaco.azimut.domain.filter.VisitaFilter;
import ar.com.avaco.azimut.epservice.VisitaEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class VisitaRestController extends AbstractDTORestController<VisitaDTO, Long, VisitaEPService> {

	@RequestMapping(value = "/visita", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> list(VisitaFilterDTO filterDTO) {
		PageDTO<VisitaDTO> page = this.service.listFilterCount(new VisitaFilter(filterDTO), VisitaDTO.class);
		return OKPAGE(page);
	}

	@Override
	@RequestMapping(value = "/visita", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody VisitaDTO dto) throws BusinessException {
		return super.create(dto);
	}

	@Override
	@RequestMapping(value = "/visita/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@PathVariable Long id, @RequestBody VisitaDTO dto)
			throws BusinessException {
		return super.update(id, dto);
	}

	@RequestMapping(value = "/visita", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody VisitaDTO dto) throws BusinessException {
		this.service.update(dto);
		return OKDATA(true);
	}

	@Override
	@RequestMapping(value = "/visita/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "visitaEPService")
	public void setService(VisitaEPService visitaEPService) {
		super.service = visitaEPService;
	}

}
