package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.Nivel;

@Repository("nivelRepository")
public class NivelRepositoryImpl extends NJBaseRepository<Long, Nivel> implements NivelRepositoryCustom {

	public NivelRepositoryImpl(EntityManager entityManager) {
		super(Nivel.class, entityManager);
	}

}