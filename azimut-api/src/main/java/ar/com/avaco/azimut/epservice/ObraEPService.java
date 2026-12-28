package ar.com.avaco.azimut.epservice;

import ar.com.avaco.azimut.dto.ObraDTO;
import ar.com.avaco.azimut.dto.ObraListadoDTO;
import ar.com.avaco.azimut.dto.ObraPostPutDTO;
import ar.com.avaco.azimut.dto.ObraNombreDTO;
import java.util.List;
import ar.com.avaco.azimut.domain.filter.ObraFilter;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPService;
import ar.com.avaco.fwk.core.exception.BusinessException;

public interface ObraEPService extends CRUDEPService<Long, ObraDTO> {
	void create(ObraPostPutDTO dto) throws BusinessException;
	void update(Long id, ObraPostPutDTO dto) throws BusinessException;
	PageDTO<ObraListadoDTO> listFilterCountWithNiveles(ObraFilter filter);
    List<ObraNombreDTO> listAllActivasOrdenadasPorNombre();

}
