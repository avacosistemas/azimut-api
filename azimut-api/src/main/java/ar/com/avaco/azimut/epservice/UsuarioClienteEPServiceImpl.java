package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.UsuarioCliente;
import ar.com.avaco.azimut.dto.UsuarioClienteDTO;
import ar.com.avaco.azimut.dto.UsuarioClientePostPutDTO;
import ar.com.avaco.azimut.service.ClienteService;
import ar.com.avaco.azimut.service.UsuarioClienteService;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPBaseService;

@Transactional
@Service("usuarioClienteEPService")
public class UsuarioClienteEPServiceImpl extends CRUDEPBaseService<Long, UsuarioClienteDTO, UsuarioCliente, UsuarioClienteService>
		implements UsuarioClienteEPService {

	@Autowired
	private ClienteService clienteService;
	
	public UsuarioClienteEPServiceImpl() {
		super(UsuarioCliente.class, UsuarioClienteDTO.class);
	}

	@Override
	@Resource(name = "usuarioClienteService")
	protected void setService(UsuarioClienteService service) {
		this.service = service;
	}

	@Override
	public void create(UsuarioClientePostPutDTO dto) {
		UsuarioCliente map = this.modelMapper.map(dto, UsuarioCliente.class);
		map.setUsername(dto.getUsername());
		map.setNombre(dto.getName());
		map.setApellido(dto.getLastname());
		map.setEmail(dto.getEmail());
		map.setCliente(clienteService.get(dto.getIdCliente()));
		this.service.save(map);
	}
	
	@Override
	public void update(Long id, UsuarioClientePostPutDTO dto) {
		UsuarioCliente map = this.service.get(id);
		map.setUsername(dto.getUsername());
		map.setNombre(dto.getName());
		map.setApellido(dto.getLastname());
		map.setEmail(dto.getEmail());
		map.setCliente(clienteService.get(dto.getIdCliente()));
		this.service.update(map);
	}

}
