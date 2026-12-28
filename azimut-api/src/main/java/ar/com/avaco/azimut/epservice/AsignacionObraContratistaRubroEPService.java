package ar.com.avaco.azimut.epservice;

import ar.com.avaco.azimut.dto.AsignacionObraContratistaRubroDTO;
import ar.com.avaco.azimut.dto.AsignacionObraContratistaRubroPostPutDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPService;
import ar.com.avaco.fwk.core.exception.BusinessException;

public interface AsignacionObraContratistaRubroEPService extends CRUDEPService<Long, AsignacionObraContratistaRubroDTO> {
	void create(AsignacionObraContratistaRubroPostPutDTO dto) throws BusinessException;
}
