package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.UsuarioCliente;
import ar.com.avaco.azimut.repository.UsuarioClienteRepository;
import ar.com.avaco.fwk.commons.service.mail.MailSenderSMTPService;
import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.fwk.security.exception.NuclearJSecurityException;
import ar.com.avaco.fwk.security.service.UsuarioService;

@Transactional
@Service("usuarioClienteService")
public class UsuarioClienteServiceImpl extends NJBaseService<Long, UsuarioCliente, UsuarioClienteRepository>
		implements UsuarioClienteService, UsuarioGeneralService<UsuarioCliente> {

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private MailSenderSMTPService mailService;

	@Value("${email.from.registro.usuario.cliente}")
	private String from;

	@Value("${email.subject.registro.usuario.cliente}")
	private String subject;

	@Value("${email.body.registro.usuario.cliente}")
	private String body;

	@Override
	public UsuarioCliente save(UsuarioCliente usuario) throws NuclearJSecurityException {

		usuarioService.validarUsuario(usuario);

		// Por default el usuario se da de desbloqueado.
		usuario.setBloqueado(false);

		// La cantidad de intentos de login es cero.
		usuario.setIntentosFallidosLogin(0);

		// Por mas que luego se reenviara el password, se requerira cambio de
		// password.
		usuario.setRequiereCambioPassword(false);

		String tmppass = usuarioService.generarPasswordAleatorio();

		usuario.setPassword(usuarioService.encodePassword(tmppass));

		usuario = getRepository().save(usuario);

		body = body.replaceAll("%nombreCompleto%", usuario.getNombreApellido());
		body = body.replaceAll("%username%", usuario.getUsername());
		body = body.replaceAll("%tmpass%", tmppass);
		
		mailService.sendMail(from, usuario.getEmail(), subject, body, null);

		return usuario;

	}

	@Resource(name = "usuarioClienteRepository")
	void setRepository(UsuarioClienteRepository usuarioClienteRepository) {
		this.repository = usuarioClienteRepository;
	}

}
