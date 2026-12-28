package ar.com.avaco.azimut.dto;

import java.util.HashSet;
import java.util.Set;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.type.StandardBasicTypes;

import ar.com.avaco.azimut.domain.EstadoObra;
import ar.com.avaco.fwk.core.component.dto.entity.DTOEntity;

public class ObraListadoDTO extends DTOEntity<Long> {

	private Long id;
	private String codigo;
	private String nombre;
	private String clienteNombre;
	private ObraClienteDTO cliente;
	private String domcilio;
	private String coordenadasGPS;
	private ObraUsuarioDTO directorObra;
	private ObraUsuarioDTO supervisor;
	private EstadoObra estado;
	private String fechaUltimaVisita;
	private Set<NivelDTO> niveles = new HashSet<NivelDTO>();
	private Set<LocalDTO> locales = new HashSet<LocalDTO>();
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private LocalDate fechaInicio;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private LocalDate fechaFinPrevista;
	private String notas;

	@Override
	public ProjectionList getProjections() {
		return Projections.projectionList()
				.add(Projections.property("id"), "id")
				.add(Projections.property("codigo"), "codigo")
				.add(Projections.property("nombre"), "nombre")
				.add(Projections.property("cliente.nombre"), "clienteNombre")
				.add(Projections.property("estado"), "estado")
				.add(Projections.sqlProjection(
						"(select to_char(max(v.FECHA), 'DD/MM/YYYY') from VISITA v where v.ID_OBRA = {alias}.ID_OBRA) as fechaUltimaVisita",
						new String[] { "fechaUltimaVisita" },
						new org.hibernate.type.Type[] { StandardBasicTypes.STRING }));
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getClienteNombre() {
		return clienteNombre;
	}

	public void setClienteNombre(String clienteNombre) {
		this.clienteNombre = clienteNombre;
	}

	public ObraClienteDTO getCliente() { return cliente; }
	public void setCliente(ObraClienteDTO cliente) { this.cliente = cliente; }
	public String getDomcilio() { return domcilio; }
	public void setDomcilio(String domcilio) { this.domcilio = domcilio; }
	public String getCoordenadasGPS() { return coordenadasGPS; }
	public void setCoordenadasGPS(String coordenadasGPS) { this.coordenadasGPS = coordenadasGPS; }
	public ObraUsuarioDTO getDirectorObra() { return directorObra; }
	public void setDirectorObra(ObraUsuarioDTO directorObra) { this.directorObra = directorObra; }
	public ObraUsuarioDTO getSupervisor() { return supervisor; }
	public void setSupervisor(ObraUsuarioDTO supervisor) { this.supervisor = supervisor; }
	public LocalDate getFechaInicio() { return fechaInicio; }
	public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
	public LocalDate getFechaFinPrevista() { return fechaFinPrevista; }
	public void setFechaFinPrevista(LocalDate fechaFinPrevista) { this.fechaFinPrevista = fechaFinPrevista; }
	public String getNotas() { return notas; }
	public void setNotas(String notas) { this.notas = notas; }

	public EstadoObra getEstado() {
		return estado;
	}

	public void setEstado(EstadoObra estado) {
		this.estado = estado;
	}

	public String getFechaUltimaVisita() {
		return fechaUltimaVisita;
	}

	public void setFechaUltimaVisita(String fechaUltimaVisita) {
		this.fechaUltimaVisita = fechaUltimaVisita;
	}

	public Set<NivelDTO> getNiveles() {
		return niveles;
	}

	public void setNiveles(Set<NivelDTO> niveles) {
		this.niveles = niveles;
	}

	public Set<LocalDTO> getLocales() { return locales; }
	public void setLocales(Set<LocalDTO> locales) { this.locales = locales; }

}
