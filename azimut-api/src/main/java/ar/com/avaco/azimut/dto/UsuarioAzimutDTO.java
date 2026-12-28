package ar.com.avaco.azimut.dto;

import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

public class UsuarioAzimutDTO extends UsuarioGeneralDTO {
	private static final long serialVersionUID = 1L;

	@Override
	public ProjectionList getProjections() {
		return Projections.projectionList()
				.add(Projections.property("id"), "id")
				.add(Projections.property("username"), "username")
				.add(Projections.property("nombre"), "name")
				.add(Projections.property("apellido"), "lastname")
				.add(Projections.property("email"), "email")
				.add(Projections.property("tipoUsuario"), "tipoUsuario");
	}
}
