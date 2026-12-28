package ar.com.avaco.azimut.domain;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Embeddable
public class Ubicacion {

	@ManyToOne
	@JoinColumn(name = "ID_NIVEL")
	private Nivel nivel;

	@Column(name = "DENOMINACION")
	private String denominacion;

	@ManyToOne
	@JoinColumn(name = "ID_LOCAL")
	private Local local;

	@Column(name = "SECTOR")
	private String sector;

	public Nivel getNivel() {
		return nivel;
	}

	public void setNivel(Nivel nivel) {
		this.nivel = nivel;
	}

	public String getDenominacion() {
		return denominacion;
	}

	public void setDenominacion(String denominacion) {
		this.denominacion = denominacion;
	}

	public Local getLocal() {
		return local;
	}

	public void setLocal(Local local) {
		this.local = local;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

}
