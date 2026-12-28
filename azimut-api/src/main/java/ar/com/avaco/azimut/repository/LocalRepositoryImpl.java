package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.azimut.domain.Local;
import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;

@Repository("localRepository")
public class LocalRepositoryImpl extends NJBaseRepository<Long, Local> implements LocalRepositoryCustom {
	public LocalRepositoryImpl(EntityManager entityManager) {
		super(Local.class, entityManager);
	}
}
