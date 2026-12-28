package ar.com.avaco.azimut.service;

import ar.com.avaco.fwk.core.component.service.NJService;
import ar.com.avaco.azimut.domain.Obra;
import java.util.List;

public interface ObraService extends NJService<Long, Obra> {
    List<Obra> findAllActivasOrdenadasPorNombre();

}
