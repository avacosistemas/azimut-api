package ar.com.avaco.azimut.dto.filter;

import java.time.LocalDate;

import ar.com.avaco.azimut.domain.EstadoObra;
import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class ObraFilterDTO extends SortPageDTO {

	private String codigo;

	private String nombre;

	private Long idCliente;

	private EstadoObra estado;

	private Long idInspector;

	private Long idDirector;

	private LocalDate fechaDesde;

	private LocalDate fechaHasta;

	private String tipoFecha;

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

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public EstadoObra getEstado() {
		return estado;
	}

	public void setEstado(EstadoObra estado) {
		this.estado = estado;
	}

	public Long getIdInspector() {
		return idInspector;
	}

	public void setIdInspector(Long idInspector) {
		this.idInspector = idInspector;
	}

	public Long getIdDirector() {
		return idDirector;
	}

	public void setIdDirector(Long idDirector) {
		this.idDirector = idDirector;
	}

	public LocalDate getFechaDesde() {
		return fechaDesde;
	}

	public void setFechaDesde(LocalDate fechaDesde) {
		this.fechaDesde = fechaDesde;
	}

	public LocalDate getFechaHasta() {
		return fechaHasta;
	}

	public void setFechaHasta(LocalDate fechaHasta) {
		this.fechaHasta = fechaHasta;
	}

	public String getTipoFecha() {
		return tipoFecha;
	}

	public void setTipoFecha(String tipoFecha) {
		this.tipoFecha = tipoFecha;
	}

}
