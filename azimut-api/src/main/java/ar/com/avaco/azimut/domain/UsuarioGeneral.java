package ar.com.avaco.azimut.domain;

import javax.persistence.Entity;
import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import ar.com.avaco.fwk.security.domain.Usuario;

@Entity
@Table(name = "USUARIO_GENERAL")
public abstract class UsuarioGeneral extends Usuario {

	private static final long serialVersionUID = 1L;

	@Enumerated(EnumType.STRING)
	@Column(name = "TIPO_USUARIO", nullable = false, length = 20)
	private TipoUsuario tipoUsuario;

	public TipoUsuario getTipoUsuario() {
		return tipoUsuario;
	}

	public void setTipoUsuario(TipoUsuario tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}
}
