package ar.com.avaco.azimut.dto;

import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

public class UsuarioClienteDTO extends UsuarioGeneralDTO {

	private static final long serialVersionUID = 7000923880089148498L;

	private Long idCliente;

	private String cliente;

	@Override
	public ProjectionList getProjections() {
		return Projections.projectionList().add(Projections.property("id"), "id")
				.add(Projections.property("username"), "username")
				.add(Projections.property("nombre"), "name")
				.add(Projections.property("apellido"), "lastname")
				.add(Projections.property("email"), "email")
				.add(Projections.property("tipoUsuario"), "tipoUsuario")
				.add(Projections.property("cliente.id"), "idCliente")
				.add(Projections.property("cliente.nombre"), "cliente");
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

}
