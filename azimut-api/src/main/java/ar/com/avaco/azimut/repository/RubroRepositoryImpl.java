package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.Rubro;

@Repository("rubroRepository")
public class RubroRepositoryImpl extends NJBaseRepository<Long, Rubro> implements RubroRepositoryCustom {

	public RubroRepositoryImpl(EntityManager entityManager) {
		super(Rubro.class, entityManager);
	}

}