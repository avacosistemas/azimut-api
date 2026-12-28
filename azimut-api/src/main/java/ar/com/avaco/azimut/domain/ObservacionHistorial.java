package ar.com.avaco.azimut.domain;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Immutable;

import ar.com.avaco.fwk.core.domain.AuditableEntity;

@Entity
@Immutable
@Table(name = "OBSERVACION_HISTORIAL")
public class ObservacionHistorial extends AuditableEntity<Long> {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "OBSERVACION_HISTORIAL_SEQ")
	@GenericGenerator(name = "OBSERVACION_HISTORIAL_SEQ", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@org.hibernate.annotations.Parameter(name = "sequence_name", value = "OBSERVACION_HISTORIAL_SEQ"),
			@org.hibernate.annotations.Parameter(name = "initial_value", value = "1"),
			@org.hibernate.annotations.Parameter(name = "increment_size", value = "1") })
	@Column(name = "ID_OBSERVACION_HISTORIAL", unique = true, nullable = false, updatable = false)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_OBSERVACION", nullable = false, updatable = false)
	private Observacion observacion;

	@ManyToOne
	@JoinColumn(name = "ID_VISITA", updatable = false)
	private Visita visita;

	@Column(name = "DESCRIPCION", nullable = false, columnDefinition = "TEXT", updatable = false)
	private String descripcion;

	@OneToMany(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	@JoinTable(name = "OBSERVACION_HISTORIAL_FOTO", joinColumns = @JoinColumn(name = "ID_OBSERVACION_HISTORIAL"), inverseJoinColumns = @JoinColumn(name = "ID_FOTO"), uniqueConstraints = @UniqueConstraint(name = "UK_HISTORIAL_FOTO", columnNames = "ID_FOTO"))
	private Set<Foto> fotos = new HashSet<Foto>();

	@Enumerated(EnumType.STRING)
	@Column(name = "ESTADO_ANTERIOR", updatable = false)
	private EstadoObservacion estadoAnterior;

	@Enumerated(EnumType.STRING)
	@Column(name = "ESTADO_ACTUAL", nullable = false, updatable = false)
	private EstadoObservacion estadoActual;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Observacion getObservacion() { return observacion; }
	public void setObservacion(Observacion observacion) { this.observacion = observacion; }
	public Visita getVisita() { return visita; }
	public void setVisita(Visita visita) { this.visita = visita; }
	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
	public Set<Foto> getFotos() { return fotos; }
	public void setFotos(Set<Foto> fotos) { this.fotos = fotos == null ? new HashSet<Foto>() : fotos; }
	public EstadoObservacion getEstadoAnterior() { return estadoAnterior; }
	public void setEstadoAnterior(EstadoObservacion estadoAnterior) { this.estadoAnterior = estadoAnterior; }
	public EstadoObservacion getEstadoActual() { return estadoActual; }
	public void setEstadoActual(EstadoObservacion estadoActual) { this.estadoActual = estadoActual; }
}
