package ar.com.avaco.azimut.controller;

import javax.annotation.Resource;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ar.com.avaco.azimut.dto.AsignacionObraContratistaRubroDTO;
import ar.com.avaco.azimut.dto.AsignacionObraContratistaRubroListadoDTO;
import ar.com.avaco.azimut.dto.AsignacionObraContratistaRubroPostPutDTO;
import ar.com.avaco.azimut.dto.filter.AsignacionObraContratistaRubroFilterDTO;
import ar.com.avaco.azimut.domain.filter.AsignacionObraContratistaRubroFilter;
import ar.com.avaco.azimut.epservice.AsignacionObraContratistaRubroEPService;
import ar.com.avaco.fwk.core.component.controller.AbstractDTORestController;
import ar.com.avaco.fwk.core.component.dto.JSONResponse;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.exception.BusinessException;

@RestController
public class AsignacionObraContratistaRubroRestController extends AbstractDTORestController<AsignacionObraContratistaRubroDTO, Long, AsignacionObraContratistaRubroEPService> {

	@RequestMapping(value = "/asignacionObraContratistaRubro", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> list(@RequestParam("idObra") Long idObra,
			AsignacionObraContratistaRubroFilterDTO filterDTO) {
		filterDTO.setIdObra(idObra);
		PageDTO<AsignacionObraContratistaRubroListadoDTO> page = this.service.listFilterCount(
				new AsignacionObraContratistaRubroFilter(filterDTO), AsignacionObraContratistaRubroListadoDTO.class);
		return OKPAGE(page);
	}

	@RequestMapping(value = "/asignacionObraContratistaRubro", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> create(@RequestBody AsignacionObraContratistaRubroPostPutDTO dto) throws BusinessException {
		this.service.create(dto);
		return OKDATA(true);
	}

	@Override
	@RequestMapping(value = "/asignacionObraContratistaRubro/{id}", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<JSONResponse> delete(@PathVariable Long id) throws BusinessException {
		return super.delete(id);
	}

	@Resource(name = "asignacionObraContratistaRubroEPService")
	public void setService(AsignacionObraContratistaRubroEPService service) {
		super.service = service;
	}
}
