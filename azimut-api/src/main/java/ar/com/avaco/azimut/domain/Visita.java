package ar.com.avaco.azimut.domain;

import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import ar.com.avaco.fwk.core.domain.AuditableEntity;

@Entity
@Table(name = "VISITA")
public class Visita extends AuditableEntity<Long> {

	private static final long serialVersionUID = -7515569203985933376L;

	@Id
	@GeneratedValue(generator = "VISITA_SEQ")
	@GenericGenerator(name = "VISITA_SEQ", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@org.hibernate.annotations.Parameter(name = "sequence_name", value = "VISITA_SEQ"),
			@org.hibernate.annotations.Parameter(name = "initial_value", value = "1"),
			@org.hibernate.annotations.Parameter(name = "increment_size", value = "1") })
	@Column(name = "ID_VISITA", unique = true, nullable = false)
	private Long id;

	@Column(name = "NUMERO")
	private Long numero;

	@Column(name = "FECHA")
	private LocalDate fecha;

	@Column(name = "HORA_INICIO")
	private LocalTime horaInicio;

	@Column(name = "HORA_FIN")
	private LocalTime horaFin;
	
	@Column(name = "CONDICIONES_CLIMATICAS")
	private String condicionesClimaticas;

	@Column(name = "COMENTARIOS")
	private String comentarios;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_OBRA", nullable = false)
	private Obra obra;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_INSPECTOR", nullable = false)
	private UsuarioAzimut inspector;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getNumero() {
		return numero;
	}

	public void setNumero(Long numero) {
		this.numero = numero;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public LocalTime getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(LocalTime horaInicio) {
		this.horaInicio = horaInicio;
	}

	public LocalTime getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(LocalTime horaFin) {
		this.horaFin = horaFin;
	}

	public String getCondicionesClimaticas() {
		return condicionesClimaticas;
	}

	public void setCondicionesClimaticas(String condicionesClimaticas) {
		this.condicionesClimaticas = condicionesClimaticas;
	}

	public String getComentarios() {
		return comentarios;
	}

	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}

	public Obra getObra() {
		return obra;
	}

	public void setObra(Obra obra) {
		this.obra = obra;
	}

	public UsuarioAzimut getInspector() {
		return inspector;
	}

	public void setInspector(UsuarioAzimut inspector) {
		this.inspector = inspector;
	}

}
