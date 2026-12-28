package ar.com.avaco.azimut.dto;

import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

public class AsignacionObraContratistaRubroDTO extends DTOAuditableEntity<Long> {
	private Long id;
	private ObraDTO obra;
	private ContratistaDTO contratista;
	private RubroDTO rubro;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public ObraDTO getObra() { return obra; }
	public void setObra(ObraDTO obra) { this.obra = obra; }
	public ContratistaDTO getContratista() { return contratista; }
	public void setContratista(ContratistaDTO contratista) { this.contratista = contratista; }
	public RubroDTO getRubro() { return rubro; }
	public void setRubro(RubroDTO rubro) { this.rubro = rubro; }
}
