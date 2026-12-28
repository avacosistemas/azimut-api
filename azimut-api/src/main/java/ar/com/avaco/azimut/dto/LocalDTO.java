package ar.com.avaco.azimut.dto;

import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

public class LocalDTO extends DTOAuditableEntity<Long> {
	private Long id;
	private String codigo;
	private String denominacion;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }
	public String getDenominacion() { return denominacion; }
	public void setDenominacion(String denominacion) { this.denominacion = denominacion; }
}
