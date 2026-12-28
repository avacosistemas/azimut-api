package ar.com.avaco.azimut.dto;

import ar.com.avaco.azimut.domain.TipoUsuario;
import ar.com.avaco.fwk.security.dto.UsuarioDTO;

/**
 * Referencia segura de usuario; omite password y accesos del framework de
 * seguridad.
 */
public abstract class UsuarioGeneralDTO extends UsuarioDTO {

	private static final long serialVersionUID = -3394152632485824296L;
	
	private TipoUsuario tipoUsuario;

	public TipoUsuario getTipoUsuario() {
		return tipoUsuario;
	}

	public void setTipoUsuario(TipoUsuario tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}
}
