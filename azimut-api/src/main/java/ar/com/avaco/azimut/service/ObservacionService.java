package ar.com.avaco.azimut.service;

import ar.com.avaco.fwk.core.component.service.NJService;
import ar.com.avaco.azimut.domain.Observacion;
import java.util.List;

public interface ObservacionService extends NJService<Long, Observacion> {
    List<Observacion> findByObraIdAndEstadosSeguimiento(Long obraId);

}
