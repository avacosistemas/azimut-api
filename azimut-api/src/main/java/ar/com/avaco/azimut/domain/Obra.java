package ar.com.avaco.azimut.domain;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import ar.com.avaco.fwk.core.domain.AuditableEntity;

@Entity
@Table(name = "OBRA")
public class Obra extends AuditableEntity<Long> {

	private static final long serialVersionUID = -7515569203985933376L;

	@Id
	@GeneratedValue(generator = "OBRA_SEQ")
	@GenericGenerator(name = "OBRA_SEQ", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@org.hibernate.annotations.Parameter(name = "sequence_name", value = "OBRA_SEQ"),
			@org.hibernate.annotations.Parameter(name = "initial_value", value = "1"),
			@org.hibernate.annotations.Parameter(name = "increment_size", value = "1") })
	@Column(name = "ID_OBRA", unique = true, nullable = false)
	private Long id;

	@Column(name = "CODIGO")
	private String codigo;

	@Column(name = "NOMBRE")
	private String nombre;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_CLIENTE", nullable = false)
	private Cliente cliente;

	@Column(name = "DOMICILIO")
	private String domcilio;

	@Column(name = "COORDENADAS")
	private String coordenadasGPS;

	@ManyToOne(optional = true)
	@JoinColumn(name = "ID_USR_DIRECTOR", nullable = true)
	private UsuarioCliente directorObra;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_USR_SUPERVISOR", nullable = false)
	private UsuarioAzimut supervisor;

	@ManyToMany
	@javax.persistence.JoinTable(name = "OBRA_NIVEL", joinColumns = @JoinColumn(name = "ID_OBRA"), inverseJoinColumns = @JoinColumn(name = "ID_NIVEL"))
	private Set<Nivel> niveles = new HashSet<Nivel>();

	@ManyToMany
	@javax.persistence.JoinTable(name = "OBRA_LOCAL", joinColumns = @JoinColumn(name = "ID_OBRA"), inverseJoinColumns = @JoinColumn(name = "ID_LOCAL"))
	private Set<Local> locales = new HashSet<Local>();

	@Column(name = "FECHA_INICIO")
	private LocalDate fechaInicio;

	@Column(name = "FECHA_FIN_PREVISTA")
	private LocalDate fechaFinPrevista;

	@Column(name = "ESTADO")
	@Enumerated(EnumType.STRING)
	private EstadoObra estado;

	@Column(name = "NOTAS")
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

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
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

	public UsuarioCliente getDirectorObra() {
		return directorObra;
	}

	public void setDirectorObra(UsuarioCliente directorObra) {
		this.directorObra = directorObra;
	}

	public UsuarioAzimut getSupervisor() {
		return supervisor;
	}

	public void setSupervisor(UsuarioAzimut supervisor) {
		this.supervisor = supervisor;
	}

	public Set<Nivel> getNiveles() {
		return niveles;
	}

	public void setNiveles(Set<Nivel> niveles) {
		this.niveles = niveles;
	}

	public Set<Local> getLocales() { return locales; }
	public void setLocales(Set<Local> locales) { this.locales = locales; }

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
