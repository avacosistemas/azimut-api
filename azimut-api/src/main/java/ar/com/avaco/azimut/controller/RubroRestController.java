package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.dto.RubroDTO;
import ar.com.avaco.azimut.epservice.RubroEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class RubroRestController extends AbstractDTORestController<RubroDTO, Long, RubroEPService> {

	@Override
	@RequestMapping(value = "/rubro", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> list() {
		return super.list();
	}

	@Override
	@RequestMapping(value = "/rubro", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody RubroDTO dto) throws BusinessException {
		return super.create(dto);
	}

	@RequestMapping(value = "/rubro", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> update(@RequestBody RubroDTO dto) throws BusinessException {
		return super.update(dto.getId(), dto);
	}

	@Override
	@RequestMapping(value = "/rubro/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "rubroEPService")
	public void setService(RubroEPService rubroEPService) {
		super.service = rubroEPService;
	}

}