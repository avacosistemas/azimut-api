package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.UsuarioContratista;

@Repository("usuarioContratistaRepository")
public class UsuarioContratistaRepositoryImpl extends NJBaseRepository<Long, UsuarioContratista> implements UsuarioContratistaRepositoryCustom {

	public UsuarioContratistaRepositoryImpl(EntityManager entityManager) {
		super(UsuarioContratista.class, entityManager);
	}

}