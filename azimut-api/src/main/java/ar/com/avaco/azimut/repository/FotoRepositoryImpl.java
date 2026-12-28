package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.azimut.domain.Foto;
import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;

@Repository("fotoRepository")
public class FotoRepositoryImpl extends NJBaseRepository<Long, Foto> implements FotoRepositoryCustom {
	public FotoRepositoryImpl(EntityManager entityManager) {
		super(Foto.class, entityManager);
	}
}
