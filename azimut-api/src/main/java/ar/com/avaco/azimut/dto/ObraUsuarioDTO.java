package ar.com.avaco.azimut.dto;

/** Usuario embebido en el listado de obras, con el formato del autocomplete. */
public class ObraUsuarioDTO {
	private Long id;
	private String name;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
}
