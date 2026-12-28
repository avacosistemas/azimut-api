package ar.com.avaco.azimut.domain;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "USUARIO_CONTRATISTA")
public class UsuarioContratista extends UsuarioGeneral {

	private static final long serialVersionUID = 1L;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_CONTRATISTA", nullable = false)
	private Contratista contratista;

	public UsuarioContratista() {
		setTipoUsuario(TipoUsuario.CONTRATISTA);
	}

	public Contratista getContratista() { return contratista; }
	public void setContratista(Contratista contratista) { this.contratista = contratista; }
}
