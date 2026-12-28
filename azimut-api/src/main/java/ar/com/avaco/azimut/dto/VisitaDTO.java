package ar.com.avaco.azimut.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

public class VisitaDTO extends DTOAuditableEntity<Long> {

	private Long id;
	private Long numero;
	private LocalDate fecha;
	private LocalTime horaInicio;
	private LocalTime horaFin;
	private String condicionesClimaticas;
	private String comentarios;
	private ObraDTO obra;
	private UsuarioAzimutDTO inspector;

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

	public ObraDTO getObra() {
		return obra;
	}

	public String getObraNombre() { return obra == null ? null : obra.getNombre(); }

	public void setObra(ObraDTO obra) {
		this.obra = obra;
	}

	public UsuarioAzimutDTO getInspector() {
		return inspector;
	}

	public String getInspectorNombre() {
		if (inspector == null) return null;
		String nombre = inspector.getName() == null ? "" : inspector.getName();
		String apellido = inspector.getLastname() == null ? "" : inspector.getLastname();
		return (nombre + " " + apellido).trim();
	}

	public void setInspector(UsuarioAzimutDTO inspector) {
		this.inspector = inspector;
	}

}
