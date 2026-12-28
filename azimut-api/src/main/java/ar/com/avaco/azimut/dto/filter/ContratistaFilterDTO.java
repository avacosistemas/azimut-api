package ar.com.avaco.azimut.dto.filter;

import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class ContratistaFilterDTO extends SortPageDTO {

	private String name;
	private String email;
	private String telefono;
	private String domicilio;
	private Long idRubro;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }
	public String getDomicilio() { return domicilio; }
	public void setDomicilio(String domicilio) { this.domicilio = domicilio; }

	public Long getIdRubro() {
		return idRubro;
	}

	public void setIdRubro(Long idRubro) {
		this.idRubro = idRubro;
	}
}
