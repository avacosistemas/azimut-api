package ar.com.avaco.azimut.dto;

import java.util.HashSet;
import java.util.Set;

import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

public class ContratistaDTO extends DTOAuditableEntity<Long> {
	private Long id;
	private String nombre;
	private String domicilio;
	private String email;
	private String telefono;
	private Set<RubroDTO> rubros = new HashSet<RubroDTO>();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getDomicilio() { return domicilio; }
	public void setDomicilio(String domicilio) { this.domicilio = domicilio; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }
	public Set<RubroDTO> getRubros() { return rubros; }
	public void setRubros(Set<RubroDTO> rubros) { this.rubros = rubros; }
}
