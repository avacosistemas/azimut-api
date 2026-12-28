package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.UsuarioAzimut;
import ar.com.avaco.azimut.domain.filter.UsuarioAzimutFilter;
import ar.com.avaco.azimut.repository.UsuarioAzimutRepository;
import ar.com.avaco.fwk.commons.service.mail.MailSenderSMTPService;
import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.fwk.security.exception.NuclearJSecurityException;
import ar.com.avaco.fwk.security.service.UsuarioService;

@Transactional
@Service("usuarioAzimutService")
public class UsuarioAzimutServiceImpl extends NJBaseService<Long, UsuarioAzimut, UsuarioAzimutRepository> implements UsuarioAzimutService {
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private MailSenderSMTPService mailService;

	@Value("${email.from.registro.usuario.azimut:${email.from.registro.usuario.cliente}}")
	private String from;

	@Value("${email.subject.registro.usuario.azimut:Alta de usuario Azimut}")
	private String subject;

	@Value("${email.body.registro.usuario.azimut:Se creó tu usuario Azimut. Usuario: %username%. Contraseña temporal: %tmpass%.}")
	private String body;

	@Override
	public UsuarioAzimut save(UsuarioAzimut usuario) throws NuclearJSecurityException {
		usuarioService.validarUsuario(usuario);
		usuario.setBloqueado(false);
		usuario.setIntentosFallidosLogin(0);
		usuario.setRequiereCambioPassword(false);

		String temporaryPassword = usuarioService.generarPasswordAleatorio();
		usuario.setPassword(usuarioService.encodePassword(temporaryPassword));
		usuario = getRepository().save(usuario);

		String message = body.replace("%nombreCompleto%", usuario.getNombreApellido())
				.replace("%username%", usuario.getUsername())
				.replace("%tmpass%", temporaryPassword);
		mailService.sendMail(from, usuario.getEmail(), subject, message, null);
		return usuario;
	}

	@Resource(name = "usuarioAzimutRepository")
	void setRepository(UsuarioAzimutRepository repository) {
		this.repository = repository;
	}

	@Override
	public java.util.List<UsuarioAzimut> listByPermission(UsuarioAzimutFilter filter) {
		return getRepository().listByPermission(filter);
	}

	@Override
	public long countByPermission(UsuarioAzimutFilter filter) {
		return getRepository().countByPermission(filter);
	}
}
