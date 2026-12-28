package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.azimut.domain.Contratista;
import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;

@Repository("contratistaRepository")
public class ContratistaRepositoryImpl extends NJBaseRepository<Long, Contratista> implements ContratistaRepositoryCustom {
	public ContratistaRepositoryImpl(EntityManager entityManager) {
		super(Contratista.class, entityManager);
	}
}
