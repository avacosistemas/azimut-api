package ar.com.avaco.azimut.dto;

import java.util.HashSet;
import java.util.Set;

import ar.com.avaco.azimut.domain.EstadoObservacion;
import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

/** DTO de lectura/creación de eventos; el historial es inmutable y no debe exponerse como CRUD completo. */
public class ObservacionHistorialDTO extends DTOAuditableEntity<Long> {
	private Long id;
	private ObservacionDTO observacion;
	private VisitaDTO visita;
	private String descripcion;
	private Set<FotoDTO> fotos = new HashSet<FotoDTO>();
	private EstadoObservacion estadoAnterior;
	private EstadoObservacion estadoActual;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public ObservacionDTO getObservacion() { return observacion; }
	public void setObservacion(ObservacionDTO observacion) { this.observacion = observacion; }
	public VisitaDTO getVisita() { return visita; }
	public void setVisita(VisitaDTO visita) { this.visita = visita; }
	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
	public Set<FotoDTO> getFotos() { return fotos; }
	public void setFotos(Set<FotoDTO> fotos) { this.fotos = fotos; }
	public EstadoObservacion getEstadoAnterior() { return estadoAnterior; }
	public void setEstadoAnterior(EstadoObservacion estadoAnterior) { this.estadoAnterior = estadoAnterior; }
	public EstadoObservacion getEstadoActual() { return estadoActual; }
	public void setEstadoActual(EstadoObservacion estadoActual) { this.estadoActual = estadoActual; }
}
