package ar.com.avaco.azimut.epservice;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.UsuarioAzimut;
import ar.com.avaco.azimut.domain.filter.UsuarioAzimutFilter;
import ar.com.avaco.azimut.dto.UsuarioAzimutDTO;
import ar.com.avaco.azimut.dto.UsuarioAzimutPostPutDTO;
import ar.com.avaco.azimut.service.UsuarioAzimutService;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPBaseService;

@Transactional
@Service("usuarioAzimutEPService")
public class UsuarioAzimutEPServiceImpl extends CRUDEPBaseService<Long, UsuarioAzimutDTO, UsuarioAzimut, UsuarioAzimutService>
		implements UsuarioAzimutEPService {

	public UsuarioAzimutEPServiceImpl() {
		super(UsuarioAzimut.class, UsuarioAzimutDTO.class);
	}

	@Override
	@Resource(name = "usuarioAzimutService")
	protected void setService(UsuarioAzimutService service) {
		this.service = service;
	}

	@Override
	public PageDTO<UsuarioAzimutDTO> listFilterByPermission(UsuarioAzimutFilter filter) {
		List<UsuarioAzimutDTO> usuarios = new ArrayList<UsuarioAzimutDTO>();
		for (UsuarioAzimut usuario : this.service.listByPermission(filter)) {
			UsuarioAzimutDTO dto = new UsuarioAzimutDTO();
			dto.setId(usuario.getId());
			dto.setUsername(usuario.getUsername());
			dto.setName(usuario.getNombre());
			dto.setLastname(usuario.getApellido());
			dto.setEmail(usuario.getEmail());
			dto.setTipoUsuario(usuario.getTipoUsuario());
			usuarios.add(dto);
		}

		PageDTO<UsuarioAzimutDTO> page = new PageDTO<UsuarioAzimutDTO>();
		page.setList(usuarios);
		page.setTotalReg(Math.toIntExact(this.service.countByPermission(filter)));
		page.setPageSize(filter.getRows());
		page.setPage(filter.getFirst());
		return page;
	}

	@Override
	public void create(UsuarioAzimutPostPutDTO dto) {
		UsuarioAzimut usuario = this.modelMapper.map(dto, UsuarioAzimut.class);
		usuario.setUsername(dto.getUsername());
		usuario.setNombre(dto.getName());
		usuario.setApellido(dto.getLastname());
		usuario.setEmail(dto.getEmail());
		this.service.save(usuario);
	}

	@Override
	public void update(Long id, UsuarioAzimutPostPutDTO dto) {
		UsuarioAzimut usuario = this.service.get(id);
		usuario.setUsername(dto.getUsername());
		usuario.setNombre(dto.getName());
		usuario.setApellido(dto.getLastname());
		usuario.setEmail(dto.getEmail());
		this.service.update(usuario);
	}
}
