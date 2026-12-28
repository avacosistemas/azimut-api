package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.Sector;

@Repository("sectorRepository")
public class SectorRepositoryImpl extends NJBaseRepository<Long, Sector> implements SectorRepositoryCustom {

	public SectorRepositoryImpl(EntityManager entityManager) {
		super(Sector.class, entityManager);
	}

}