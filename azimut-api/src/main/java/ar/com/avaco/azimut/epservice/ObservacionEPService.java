package ar.com.avaco.azimut.epservice;

import ar.com.avaco.azimut.dto.ObservacionDTO;
import java.util.List;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPService;

public interface ObservacionEPService extends CRUDEPService<Long, ObservacionDTO> {
    List<ObservacionDTO> listByObraIdAndEstadosSeguimiento(Long obraId);

}
