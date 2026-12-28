package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.domain.filter.NivelFilter;
import ar.com.avaco.azimut.dto.NivelDTO;
import ar.com.avaco.azimut.dto.filter.NivelFilterDTO;
import ar.com.avaco.azimut.epservice.NivelEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class NivelRestController extends AbstractDTORestController<NivelDTO, Long, NivelEPService> {

	@RequestMapping(value = "/nivel", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> listFilter(NivelFilterDTO nivelFilterDTO) {
		PageDTO<NivelDTO> pageDTO = this.service.listFilterCount(new NivelFilter(nivelFilterDTO), NivelDTO.class);
		return OKPAGE(pageDTO);
	}

	@RequestMapping(value = "/nivel", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody NivelDTO dto) throws BusinessException {
		this.service.save(dto);
		return OKDATA(true);
	}

	@RequestMapping(value = "/nivel", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody NivelDTO dto)
			throws BusinessException {
		this.service.update(dto);
		return OKDATA(true);
	}

	@Override
	@RequestMapping(value = "/nivel/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "nivelEPService")
	public void setService(NivelEPService nivelEPService) {
		super.service = nivelEPService;
	}

}