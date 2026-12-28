package ar.com.avaco.azimut.dto;

import java.util.Set;

public class ObraNombreDTO {
	private Long id;
	private String nombre;
	private String codigo;
	private String domicilio;
	private String clienteNombre;
	private Set<NivelDTO> niveles;
	private Set<LocalDTO> locales;
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }
	public String getDomicilio() { return domicilio; }
	public void setDomicilio(String domicilio) { this.domicilio = domicilio; }
	public String getClienteNombre() { return clienteNombre; }
	public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }
	public Set<NivelDTO> getNiveles() { return niveles; }
	public void setNiveles(Set<NivelDTO> niveles) { this.niveles = niveles; }
	public Set<LocalDTO> getLocales() { return locales; }
	public void setLocales(Set<LocalDTO> locales) { this.locales = locales; }
}
