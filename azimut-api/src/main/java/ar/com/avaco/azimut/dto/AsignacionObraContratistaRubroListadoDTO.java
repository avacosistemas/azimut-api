package ar.com.avaco.azimut.dto;

import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

import ar.com.avaco.fwk.core.component.dto.entity.DTOEntity;

public class AsignacionObraContratistaRubroListadoDTO extends DTOEntity<Long> {

	private Long id;
	private Long idObra;
	private Long idRubro;
	private String rubro;
	private Long idContratista;
	private String contratista;

	@Override
	public ProjectionList getProjections() {
		return Projections.projectionList()
				.add(Projections.property("id"), "id")
				.add(Projections.property("obra.id"), "idObra")
				.add(Projections.property("rubro.id"), "idRubro")
				.add(Projections.property("rubro.nombre"), "rubro")
				.add(Projections.property("contratista.id"), "idContratista")
				.add(Projections.property("contratista.nombre"), "contratista");
	}

	@Override
	public Long getId() {
		return id;
	}

	@Override
	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdObra() {
		return idObra;
	}

	public void setIdObra(Long idObra) {
		this.idObra = idObra;
	}

	public Long getIdRubro() {
		return idRubro;
	}

	public void setIdRubro(Long idRubro) {
		this.idRubro = idRubro;
	}

	public String getRubro() {
		return rubro;
	}

	public void setRubro(String rubro) {
		this.rubro = rubro;
	}

	public Long getIdContratista() {
		return idContratista;
	}

	public void setIdContratista(Long idContratista) {
		this.idContratista = idContratista;
	}

	public String getContratista() {
		return contratista;
	}

	public void setContratista(String contratista) {
		this.contratista = contratista;
	}
}
