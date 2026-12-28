package ar.com.avaco.azimut.repository;

import java.util.List;
import ar.com.avaco.azimut.domain.Obra;

public interface ObraRepositoryCustom {
    List<Obra> findAllActivasOrdenadasPorNombre();

}
