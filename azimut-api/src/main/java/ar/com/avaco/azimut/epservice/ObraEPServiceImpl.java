package ar.com.avaco.azimut.epservice;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Obra;
import ar.com.avaco.azimut.domain.EstadoObra;
import ar.com.avaco.azimut.domain.Local;
import ar.com.avaco.azimut.domain.Nivel;
import ar.com.avaco.azimut.domain.filter.ObraFilter;
import ar.com.avaco.azimut.dto.ObraDTO;
import ar.com.avaco.azimut.dto.ObraListadoDTO;
import ar.com.avaco.azimut.dto.ObraPostPutDTO;
import ar.com.avaco.azimut.dto.ObraNombreDTO;
import ar.com.avaco.azimut.dto.NivelDTO;
import ar.com.avaco.azimut.dto.LocalDTO;
import ar.com.avaco.azimut.service.ClienteService;
import ar.com.avaco.azimut.service.ObraService;
import ar.com.avaco.azimut.service.NivelService;
import ar.com.avaco.azimut.service.LocalService;
import ar.com.avaco.azimut.service.UsuarioAzimutService;
import ar.com.avaco.azimut.service.UsuarioClienteService;
import ar.com.avaco.fwk.core.component.dto.PageDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;
import ar.com.avaco.fwk.core.exception.BusinessException;

@Transactional
@Service("obraEPService")
public class ObraEPServiceImpl extends CRUDAuditableEPBaseService<Long, ObraDTO, Obra, ObraService>
		implements ObraEPService {
	@Resource(name = "clienteService")
	private ClienteService clienteService;

	@Resource(name = "usuarioClienteService")
	private UsuarioClienteService usuarioClienteService;

	@Resource(name = "usuarioAzimutService")
	private UsuarioAzimutService usuarioAzimutService;

	@Resource(name = "nivelService")
	private NivelService nivelService;

	@Resource(name = "localService")
	private LocalService localService;

	public ObraEPServiceImpl() {
		super(Obra.class, ObraDTO.class);
	}

	@Override
	@Resource(name = "obraService")
	protected void setService(ObraService service) {
		this.service = service;
	}

	@Override
	public PageDTO<ObraListadoDTO> listFilterCountWithNiveles(ObraFilter filter) {
		PageDTO<ObraListadoDTO> page = super.listFilterCount(filter, ObraListadoDTO.class);
		page.getList().forEach(row -> {
			Obra obra = this.service.get(row.getId());
			var cliente = new ar.com.avaco.azimut.dto.ObraClienteDTO();
			cliente.setId(obra.getCliente().getId());
			cliente.setNombre(obra.getCliente().getNombre());
			row.setCliente(cliente);
			row.setDomcilio(obra.getDomcilio());
			row.setCoordenadasGPS(obra.getCoordenadasGPS());
			row.setDirectorObra(toUsuarioClienteDTO(obra.getDirectorObra()));
			row.setSupervisor(toUsuarioAzimutDTO(obra.getSupervisor()));
			row.setFechaInicio(obra.getFechaInicio());
			row.setFechaFinPrevista(obra.getFechaFinPrevista());
			row.setNotas(obra.getNotas());
			Set<NivelDTO> niveles = obra.getNiveles().stream().map(nivel -> {
				NivelDTO nivelDTO = new NivelDTO();
				nivelDTO.setId(nivel.getId());
				nivelDTO.setNombre(nivel.getNombre());
				return nivelDTO;
			}).collect(Collectors.toSet());
			row.setNiveles(niveles);
			Set<LocalDTO> locales = obra.getLocales().stream().map(local -> {
				LocalDTO localDTO = new LocalDTO();
				localDTO.setId(local.getId());
				localDTO.setCodigo(local.getCodigo());
				localDTO.setDenominacion(local.getDenominacion());
				return localDTO;
			}).collect(Collectors.toSet());
			row.setLocales(locales);
		});
		return page;
	}

	@Override
	public List<ObraNombreDTO> listAllActivasOrdenadasPorNombre() {
		return this.service.findAllActivasOrdenadasPorNombre().stream().map(obra -> {
			ObraNombreDTO dto = new ObraNombreDTO();
			dto.setId(obra.getId());
			dto.setNombre(obra.getNombre());
			dto.setCodigo(obra.getCodigo());
			dto.setDomicilio(obra.getDomcilio());
			dto.setClienteNombre(obra.getCliente().getNombre());
			Set<NivelDTO> niveles = obra.getNiveles().stream().map(nivel -> {
				NivelDTO nivelDTO = new NivelDTO();
				nivelDTO.setId(nivel.getId());
				nivelDTO.setNombre(nivel.getNombre());
				return nivelDTO;
			}).collect(Collectors.toSet());
			dto.setNiveles(niveles);
			Set<LocalDTO> locales = obra.getLocales().stream().map(local -> {
				LocalDTO localDTO = new LocalDTO();
				localDTO.setId(local.getId());
				localDTO.setCodigo(local.getCodigo());
				localDTO.setDenominacion(local.getDenominacion());
				return localDTO;
			}).collect(Collectors.toSet());
			dto.setLocales(locales);
			return dto;
		}).collect(Collectors.toList());
	}

	private ar.com.avaco.azimut.dto.ObraUsuarioDTO toUsuarioClienteDTO(
			ar.com.avaco.azimut.domain.UsuarioCliente usuario) {
		if (usuario == null)
			return null;
		var dto = new ar.com.avaco.azimut.dto.ObraUsuarioDTO();
		dto.setId(usuario.getId());
		dto.setName(usuario.getNombre());
		return dto;
	}

	private ar.com.avaco.azimut.dto.ObraUsuarioDTO toUsuarioAzimutDTO(
			ar.com.avaco.azimut.domain.UsuarioAzimut usuario) {
		if (usuario == null)
			return null;
		var dto = new ar.com.avaco.azimut.dto.ObraUsuarioDTO();
		dto.setId(usuario.getId());
		dto.setName(usuario.getNombre());
		return dto;
	}

	@Override
	public void create(ObraPostPutDTO dto) throws BusinessException {
		Obra obra = this.modelMapper.map(dto, Obra.class);
		setRelations(obra, dto);
		obra.setEstado(EstadoObra.ACTIVA);
		this.service.save(obra);
	}

	@Override
	public void update(Long id, ObraPostPutDTO dto) throws BusinessException {
		Obra obra = this.service.get(id);
		// Map into a new instance first. Mapping nested NivelDTOs directly onto the
		// managed Obra can make ModelMapper copy their IDs into managed Nivel
		// instances already held by Hibernate's persistent collection.
		obra.setCodigo(dto.getCodigo());
		obra.setNombre(dto.getNombre());
		obra.setDomcilio(dto.getDomcilio());
		obra.setCoordenadasGPS(dto.getCoordenadasGPS());
		obra.setFechaInicio(dto.getFechaInicio());
		obra.setFechaFinPrevista(dto.getFechaFinPrevista());
		obra.setEstado(dto.getEstado());
		obra.setNotas(dto.getNotas());
		setRelations(obra, dto);
		this.service.update(obra);
	}

	private void setRelations(Obra obra, ObraPostPutDTO dto) throws BusinessException {
		var cliente = clienteService.get(dto.getIdCliente());
		if (dto.getIdDirectorObra() == null) {
			obra.setDirectorObra(null);
		} else {
			var director = usuarioClienteService.get(dto.getIdDirectorObra());
			if (director.getCliente() == null || !Objects.equals(director.getCliente().getId(), cliente.getId())) {
				throw new BusinessException("El director de obra debe pertenecer al cliente seleccionado.");
			}
			obra.setDirectorObra(director);
		}
		obra.setCliente(cliente);
		obra.setSupervisor(usuarioAzimutService.get(dto.getIdSupervisor()));
		Set<Nivel> niveles = dto.getNiveles() == null ? new HashSet<Nivel>()
				: dto.getNiveles().stream().map(NivelDTO::getId).filter(Objects::nonNull).map(nivelService::get)
						.collect(Collectors.toSet());
		obra.setNiveles(niveles);
		Set<Local> locales = dto.getLocales() == null ? new HashSet<Local>()
				: dto.getLocales().stream().map(LocalDTO::getId).filter(Objects::nonNull).map(localService::get)
						.collect(Collectors.toSet());
		obra.setLocales(locales);
	}

}
