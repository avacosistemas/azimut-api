package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.Visita;

@Repository("visitaRepository")
public class VisitaRepositoryImpl extends NJBaseRepository<Long, Visita> implements VisitaRepositoryCustom {

	public VisitaRepositoryImpl(EntityManager entityManager) {
		super(Visita.class, entityManager);
	}

}