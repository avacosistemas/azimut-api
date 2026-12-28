package ar.com.avaco.azimut.dto.filter;

import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class UsuarioClienteFilterDTO extends SortPageDTO {

	private Long idCliente;

	private String nombre;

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

}
