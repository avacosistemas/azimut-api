package ar.com.avaco.azimut.dto;

import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

public class SectorDTO extends DTOAuditableEntity<Long> {

	private Long id;
	private String nombre;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}
