package ar.com.avaco.azimut.dto;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonFormat;
import ar.com.avaco.azimut.domain.EstadoObra;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Flat request DTO used by the admin form; relationships are resolved by ID.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ObraPostPutDTO {
	private Long id;
	private String codigo;
	private String nombre;
	private String domcilio;
	private String coordenadasGPS;
	private Long idCliente;
	private Long idDirectorObra;
	private Long idSupervisor;
	private Set<NivelDTO> niveles = new HashSet<NivelDTO>();
	private Set<LocalDTO> locales = new HashSet<LocalDTO>();
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private LocalDate fechaInicio;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private LocalDate fechaFinPrevista;
	private EstadoObra estado;
	private String notas;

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

	public String getDomcilio() {
		return domcilio;
	}

	public void setDomcilio(String domcilio) {
		this.domcilio = domcilio;
	}

	public String getCoordenadasGPS() {
		return coordenadasGPS;
	}

	public void setCoordenadasGPS(String coordenadasGPS) {
		this.coordenadasGPS = coordenadasGPS;
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public Long getIdDirectorObra() {
		return idDirectorObra;
	}

	public void setIdDirectorObra(Long idDirectorObra) {
		this.idDirectorObra = idDirectorObra;
	}

	public Long getIdSupervisor() {
		return idSupervisor;
	}

	public void setIdSupervisor(Long idSupervisor) {
		this.idSupervisor = idSupervisor;
	}

	public Set<NivelDTO> getNiveles() {
		return niveles;
	}

	public void setNiveles(Set<NivelDTO> niveles) {
		this.niveles = niveles;
	}

	public Set<LocalDTO> getLocales() { return locales; }
	public void setLocales(Set<LocalDTO> locales) { this.locales = locales; }

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFinPrevista() {
		return fechaFinPrevista;
	}

	public void setFechaFinPrevista(LocalDate fechaFinPrevista) {
		this.fechaFinPrevista = fechaFinPrevista;
	}

	public EstadoObra getEstado() {
		return estado;
	}

	public void setEstado(EstadoObra estado) {
		this.estado = estado;
	}

	public String getNotas() {
		return notas;
	}

	public void setNotas(String notas) {
		this.notas = notas;
	}
}
