package ar.com.avaco.azimut.dto;

public class PostUsuarioClienteDTO extends UsuarioGeneralDTO {
	private ClienteDTO cliente;

	public ClienteDTO getCliente() { return cliente; }
	public void setCliente(ClienteDTO cliente) { this.cliente = cliente; }
}
