package ar.com.avaco.azimut.dto.filter;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class VisitaFilterDTO extends SortPageDTO {
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private LocalDate fechaDesde;
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	private LocalDate fechaHasta;
	private Long idObra;
	private Long idInspector;

	public LocalDate getFechaDesde() { return fechaDesde; }
	public void setFechaDesde(LocalDate fechaDesde) { this.fechaDesde = fechaDesde; }
	public LocalDate getFechaHasta() { return fechaHasta; }
	public void setFechaHasta(LocalDate fechaHasta) { this.fechaHasta = fechaHasta; }
	public Long getIdObra() { return idObra; }
	public void setIdObra(Long idObra) { this.idObra = idObra; }
	public Long getIdInspector() { return idInspector; }
	public void setIdInspector(Long idInspector) { this.idInspector = idInspector; }
}
