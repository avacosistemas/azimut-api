package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Cliente;
import ar.com.avaco.azimut.dto.ClienteDTO;
import ar.com.avaco.azimut.service.ClienteService;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("clienteEPService")
public class ClienteEPServiceImpl extends CRUDAuditableEPBaseService<Long, ClienteDTO, Cliente, ClienteService>
		implements ClienteEPService {

	public ClienteEPServiceImpl() {
		super(Cliente.class, ClienteDTO.class);
	}

	@Override
	@Resource(name = "clienteService")
	protected void setService(ClienteService service) {
		this.service = service;
	}

}