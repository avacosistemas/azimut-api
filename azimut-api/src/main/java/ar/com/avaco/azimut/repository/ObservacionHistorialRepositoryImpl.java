package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.ObservacionHistorial;

@Repository("observacionHistorialRepository")
public class ObservacionHistorialRepositoryImpl extends NJBaseRepository<Long, ObservacionHistorial> implements ObservacionHistorialRepositoryCustom {

	public ObservacionHistorialRepositoryImpl(EntityManager entityManager) {
		super(ObservacionHistorial.class, entityManager);
	}

}