package ar.com.avaco.azimut.dto;

public class UbicacionDTO {
	private NivelDTO nivel;
	private String denominacion;
	private LocalDTO local;
	private String sector;

	public NivelDTO getNivel() { return nivel; }
	public void setNivel(NivelDTO nivel) { this.nivel = nivel; }
	public String getDenominacion() { return denominacion; }
	public void setDenominacion(String denominacion) { this.denominacion = denominacion; }
	public LocalDTO getLocal() { return local; }
	public void setLocal(LocalDTO local) { this.local = local; }
	public String getSector() { return sector; }
	public void setSector(String sector) { this.sector = sector; }
}
