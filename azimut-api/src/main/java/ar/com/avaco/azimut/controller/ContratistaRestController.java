package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.domain.filter.ContratistaFilter;
import ar.com.avaco.azimut.dto.ContratistaDTO;
import ar.com.avaco.azimut.dto.filter.ContratistaFilterDTO;
import ar.com.avaco.azimut.epservice.ContratistaEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class ContratistaRestController extends AbstractDTORestController<ContratistaDTO, Long, ContratistaEPService> {

	@RequestMapping(value = "/contratista", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> list(ContratistaFilterDTO filterDTO) {
		PageDTO<ContratistaDTO> listFilterCount = this.service.listFilterCount(new ContratistaFilter(filterDTO));
		return OKPAGE(listFilterCount);
	}

	@Override
	@RequestMapping(value = "/contratista", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody ContratistaDTO dto) throws BusinessException {
		return super.create(dto);
	}

	@RequestMapping(value = "/contratista", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody ContratistaDTO dto)
			throws BusinessException {
		return super.update(dto.getId(), dto);
	}

	@Override
	@RequestMapping(value = "/contratista/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "contratistaEPService")
	public void setService(ContratistaEPService contratistaEPService) {
		super.service = contratistaEPService;
	}
}
