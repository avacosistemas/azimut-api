package ar.com.avaco.azimut.repository;

import ar.com.avaco.fwk.core.component.repository.NJRepository;
import ar.com.avaco.azimut.domain.Cliente;

public interface ClienteRepository extends NJRepository<Long, Cliente>, ClienteRepositoryCustom {

}