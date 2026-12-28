package ar.com.avaco.azimut.repository;

import java.util.List;
import ar.com.avaco.azimut.domain.Observacion;

public interface ObservacionRepositoryCustom {
    List<Observacion> findByObraIdAndEstadosSeguimiento(Long obraId);

}
