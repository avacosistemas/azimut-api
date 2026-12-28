package ar.com.avaco.azimut.dto;

import ar.com.avaco.fwk.core.component.dto.entity.DTOEntity;

public class UsuarioContratistaPostPutDTO extends DTOEntity<Long> {

	private static final long serialVersionUID = 176020036493058604L;

	private Long id;

	private Long idContratista;

	private String username;
	private String name;
	private String lastname;
	private String email;

	public Long getIdContratista() {
		return idContratista;
	}

	public void setIdContratista(Long idContratista) {
		this.idContratista = idContratista;
	}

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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

}
