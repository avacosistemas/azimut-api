package ar.com.avaco.azimut.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import ar.com.avaco.fwk.core.component.dto.entity.DTOEntity;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AsignacionObraContratistaRubroPostPutDTO extends DTOEntity<Long> {

	private Long id;
	private Long idObra;
	private Long idRubro;
	private Long idContratista;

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

	public Long getIdContratista() {
		return idContratista;
	}

	public void setIdContratista(Long idContratista) {
		this.idContratista = idContratista;
	}
}
