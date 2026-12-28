package ar.com.avaco.azimut.dto;

import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

public class NivelDTO extends DTOAuditableEntity<Long> {

	private Long id;

	private String nombre;

	@Override
	public ProjectionList getProjections() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.property("id"), "id");
		projectionList.add(Projections.property("nombre"), "nombre");
		return projectionList;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

}