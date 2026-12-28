package ar.com.avaco.azimut.domain;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import ar.com.avaco.fwk.core.domain.AuditableEntity;

@Entity
@Table(name = "OBSERVACION")
public class Observacion extends AuditableEntity<Long> {

	private static final long serialVersionUID = -7515569203985933376L;

	@Id
	@GeneratedValue(generator = "OBSERVACION_SEQ")
	@GenericGenerator(name = "OBSERVACION_SEQ", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@org.hibernate.annotations.Parameter(name = "sequence_name", value = "OBSERVACION_SEQ"),
			@org.hibernate.annotations.Parameter(name = "initial_value", value = "1"),
			@org.hibernate.annotations.Parameter(name = "increment_size", value = "1") })
	@Column(name = "ID_OBSERVACION", unique = true, nullable = false)
	private Long id;

	@Column(name = "CODIGO", nullable = false, unique = true)
	private String codigo;

	@Column(name = "TITULO", nullable = false)
	private String titulo;

	@OneToOne(optional = false, cascade = CascadeType.PERSIST)
	@JoinColumn(name = "ID_FOTO_PRINCIPAL", nullable = false, unique = true)
	private Foto fotoPrincipal;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_OBRA", nullable = false)
	private Obra obra;

	@OneToMany(mappedBy = "observacion", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private Set<ObservacionHistorial> historiales = new HashSet<ObservacionHistorial>();

	@Enumerated(EnumType.STRING)
	@Column(name = "ESTADO", nullable = false)
	private EstadoObservacion estado;

	@Enumerated(EnumType.STRING)
	@Column(name = "PRIORIDAD", nullable = false)
	private Prioridad prioridad;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_RUBRO", nullable = false)
	private Rubro rubro;

	@ManyToOne(optional = true)
	@JoinColumn(name = "ID_CONTRATISTA")
	private Contratista contratista;

	@Embedded
	private Ubicacion ubicacion;

	@Column(name = "FECHA_COMPROMISO")
	private LocalDate fechaCompromiso;

	@Column(name = "FECHA_CIERRE")
	private LocalDate fechaCierre;

	@Column(name = "ACCION_RECOMENDADA", columnDefinition = "TEXT")
	private String accionRecomendada;

	@Column(name = "COMENTARIOS_INTERNOS", columnDefinition = "TEXT")
	private String comentariosInternos;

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

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Foto getFotoPrincipal() {
		return fotoPrincipal;
	}

	public void setFotoPrincipal(Foto fotoPrincipal) {
		this.fotoPrincipal = fotoPrincipal;
	}

	public Obra getObra() {
		return obra;
	}

	public void setObra(Obra obra) {
		this.obra = obra;
	}

	public Set<ObservacionHistorial> getHistoriales() {
		return historiales;
	}

	public void setHistoriales(Set<ObservacionHistorial> historiales) {
		this.historiales = historiales;
	}

	public EstadoObservacion getEstado() {
		return estado;
	}

	public void setEstado(EstadoObservacion estado) {
		this.estado = estado;
	}

	public Prioridad getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(Prioridad prioridad) {
		this.prioridad = prioridad;
	}

	public Rubro getRubro() {
		return rubro;
	}

	public void setRubro(Rubro rubro) {
		this.rubro = rubro;
	}

	public Ubicacion getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(Ubicacion ubicacion) {
		this.ubicacion = ubicacion;
	}

	public LocalDate getFechaCompromiso() {
		return fechaCompromiso;
	}

	public void setFechaCompromiso(LocalDate fechaCompromiso) {
		this.fechaCompromiso = fechaCompromiso;
	}

	public LocalDate getFechaCierre() {
		return fechaCierre;
	}

	public void setFechaCierre(LocalDate fechaCierre) {
		this.fechaCierre = fechaCierre;
	}

	public String getAccionRecomendada() {
		return accionRecomendada;
	}

	public void setAccionRecomendada(String accionRecomendada) {
		this.accionRecomendada = accionRecomendada;
	}

	public String getComentariosInternos() {
		return comentariosInternos;
	}

	public void setComentariosInternos(String comentariosInternos) {
		this.comentariosInternos = comentariosInternos;
	}

	public Contratista getContratista() {
		return contratista;
	}

	public void setContratista(Contratista contratista) {
		this.contratista = contratista;
	}

}
