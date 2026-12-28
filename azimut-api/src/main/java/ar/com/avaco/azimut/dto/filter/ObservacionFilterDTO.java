package ar.com.avaco.azimut.dto.filter;

import ar.com.avaco.azimut.domain.EstadoObservacion;
import ar.com.avaco.azimut.domain.Prioridad;
import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class ObservacionFilterDTO extends SortPageDTO {
	private Long idObra;
	private EstadoObservacion estado;
	private Prioridad prioridad;
	private Long idRubro;
	private Long idContratista;

	public Long getIdObra() { return idObra; }
	public void setIdObra(Long idObra) { this.idObra = idObra; }
	public EstadoObservacion getEstado() { return estado; }
	public void setEstado(EstadoObservacion estado) { this.estado = estado; }
	public Prioridad getPrioridad() { return prioridad; }
	public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }
	public Long getIdRubro() { return idRubro; }
	public void setIdRubro(Long idRubro) { this.idRubro = idRubro; }
	public Long getIdContratista() { return idContratista; }
	public void setIdContratista(Long idContratista) { this.idContratista = idContratista; }
}
