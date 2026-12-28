package ar.com.avaco.azimut.dto;

/** Cliente embebido en el listado de obras, con los datos que usa el formulario. */
public class ObraClienteDTO {
	private Long id;
	private String nombre;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
}
