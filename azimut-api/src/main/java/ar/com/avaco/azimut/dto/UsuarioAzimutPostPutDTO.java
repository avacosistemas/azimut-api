package ar.com.avaco.azimut.dto;

import ar.com.avaco.fwk.core.component.dto.entity.DTOEntity;

public class UsuarioAzimutPostPutDTO extends DTOEntity<Long> {
	private static final long serialVersionUID = 1L;
	private Long id;
	private String username;
	private String name;
	private String lastname;
	private String email;

	@Override public Long getId() { return id; }
	@Override public void setId(Long id) { this.id = id; }
	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getLastname() { return lastname; }
	public void setLastname(String lastname) { this.lastname = lastname; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
}
