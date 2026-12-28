package ar.com.avaco.azimut.dto;

import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

public class UsuarioContratistaDTO extends UsuarioGeneralDTO {
	
	private String contratista;

	private Long idContratista;
	
	private static final long serialVersionUID = 7000923880089148498L;

	@Override
	public ProjectionList getProjections() {
		return Projections.projectionList().add(Projections.property("id"), "id")
				.add(Projections.property("username"), "username")
				.add(Projections.property("nombre"), "name")
				.add(Projections.property("apellido"), "lastname")
				.add(Projections.property("email"), "email")
				.add(Projections.property("tipoUsuario"), "tipoUsuario")
				.add(Projections.property("contratista.id"), "idContratista")
				.add(Projections.property("contratista.nombre"), "contratista");
	}

	public String getContratista() {
		return contratista;
	}

	public void setContratista(String contratista) {
		this.contratista = contratista;
	}

	public Long getIdContratista() {
		return idContratista;
	}

	public void setIdContratista(Long idContratista) {
		this.idContratista = idContratista;
	}

	
	
}
