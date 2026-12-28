package ar.com.avaco.azimut.dto.filter;

import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class NivelFilterDTO extends SortPageDTO {

	private String nombre;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}