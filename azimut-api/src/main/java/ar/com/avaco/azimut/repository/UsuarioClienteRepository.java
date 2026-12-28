package ar.com.avaco.azimut.repository;

import ar.com.avaco.fwk.core.component.repository.NJRepository;
import ar.com.avaco.azimut.domain.UsuarioCliente;

public interface UsuarioClienteRepository extends NJRepository<Long, UsuarioCliente>, UsuarioClienteRepositoryCustom {

}