package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.UsuarioContratista;
import ar.com.avaco.azimut.dto.UsuarioContratistaDTO;
import ar.com.avaco.azimut.dto.UsuarioContratistaPostPutDTO;
import ar.com.avaco.azimut.service.ContratistaService;
import ar.com.avaco.azimut.service.UsuarioContratistaService;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPBaseService;

@Transactional
@Service("usuarioContratistaEPService")
public class UsuarioContratistaEPServiceImpl extends CRUDEPBaseService<Long, UsuarioContratistaDTO, UsuarioContratista, UsuarioContratistaService>
		implements UsuarioContratistaEPService {

	@Autowired
	private ContratistaService contratistaService;
	
	public UsuarioContratistaEPServiceImpl() {
		super(UsuarioContratista.class, UsuarioContratistaDTO.class);
	}

	@Override
	public void create(UsuarioContratistaPostPutDTO dto) {
		UsuarioContratista map = this.modelMapper.map(dto, UsuarioContratista.class);
		map.setUsername(dto.getUsername());
		map.setNombre(dto.getName());
		map.setApellido(dto.getLastname());
		map.setEmail(dto.getEmail());
		map.setContratista(contratistaService.get(dto.getIdContratista()));
		this.service.save(map);
	}
	
	@Override
	public void update(Long id, UsuarioContratistaPostPutDTO dto) {
		UsuarioContratista map = this.service.get(id);
		map.setUsername(dto.getUsername());
		map.setNombre(dto.getName());
		map.setApellido(dto.getLastname());
		map.setEmail(dto.getEmail());
		map.setContratista(contratistaService.get(dto.getIdContratista()));
		this.service.update(map);
	}
	
	@Override
	@Resource(name = "usuarioContratistaService")
	protected void setService(UsuarioContratistaService service) {
		this.service = service;
	}

}