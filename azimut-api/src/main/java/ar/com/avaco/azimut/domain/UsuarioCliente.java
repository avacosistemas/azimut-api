package ar.com.avaco.azimut.domain;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "USUARIO_CLIENTE")
public class UsuarioCliente extends UsuarioGeneral {

	private static final long serialVersionUID = 1L;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_CLIENTE", nullable = false)
	private Cliente cliente;

	public UsuarioCliente() {
		setTipoUsuario(TipoUsuario.CLIENTE);
	}

	public Cliente getCliente() { return cliente; }
	public void setCliente(Cliente cliente) { this.cliente = cliente; }
}
