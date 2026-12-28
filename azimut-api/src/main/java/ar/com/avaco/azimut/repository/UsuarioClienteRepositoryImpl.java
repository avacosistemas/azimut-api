package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.UsuarioCliente;

@Repository("usuarioClienteRepository")
public class UsuarioClienteRepositoryImpl extends NJBaseRepository<Long, UsuarioCliente> implements UsuarioClienteRepositoryCustom {

	public UsuarioClienteRepositoryImpl(EntityManager entityManager) {
		super(UsuarioCliente.class, entityManager);
	}

}