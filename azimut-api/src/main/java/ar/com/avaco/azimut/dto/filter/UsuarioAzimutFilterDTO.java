package ar.com.avaco.azimut.dto.filter;

import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class UsuarioAzimutFilterDTO extends SortPageDTO {
	private String username;
	private String name;
	private String lastname;
	private String email;
	private String permiso;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPermiso() {
		return permiso;
	}

	public void setPermiso(String permiso) {
		this.permiso = permiso;
	}
}
