package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.Cliente;
import ar.com.avaco.azimut.repository.ClienteRepository;

@Transactional
@Service("clienteService")
public class ClienteServiceImpl extends NJBaseService<Long, Cliente, ClienteRepository> implements ClienteService {

	@Resource(name = "clienteRepository")
	void setRepository(ClienteRepository clienteRepository) {
		this.repository = clienteRepository;
	}

}
