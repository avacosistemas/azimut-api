package ar.com.avaco.azimut.dto;

import java.time.LocalDate;

import ar.com.avaco.azimut.domain.EstadoObservacion;
import ar.com.avaco.azimut.domain.Prioridad;
import ar.com.avaco.fwk.core.component.dto.entity.DTOAuditableEntity;

public class ObservacionDTO extends DTOAuditableEntity<Long> {

	private Long id;
	private String codigo;
	private String titulo;
	private FotoDTO fotoPrincipal;
	private ObraDTO obra;
	private EstadoObservacion estado;
	private Prioridad prioridad;
	private RubroDTO rubro;
	private ContratistaDTO contratista;
	private UbicacionDTO ubicacion;
	private LocalDate fechaCompromiso;
	private LocalDate fechaCierre;
	private String accionRecomendada;
	private String comentariosInternos;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }
	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }
	public FotoDTO getFotoPrincipal() { return fotoPrincipal; }
	public void setFotoPrincipal(FotoDTO fotoPrincipal) { this.fotoPrincipal = fotoPrincipal; }
	public String getFotoPath() { return fotoPrincipal == null ? null : fotoPrincipal.getPath(); }
	public void setFotoPath(String fotoPath) {
		if (fotoPrincipal == null) fotoPrincipal = new FotoDTO();
		fotoPrincipal.setPath(fotoPath);
	}
	public ObraDTO getObra() { return obra; }
	public String getObraNombre() { return obra == null ? null : obra.getNombre(); }
	public void setObra(ObraDTO obra) { this.obra = obra; }
	public EstadoObservacion getEstado() { return estado; }
	public void setEstado(EstadoObservacion estado) { this.estado = estado; }
	public Prioridad getPrioridad() { return prioridad; }
	public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }
	public RubroDTO getRubro() { return rubro; }
	public String getRubroNombre() { return rubro == null ? null : rubro.getNombre(); }
	public void setRubro(RubroDTO rubro) { this.rubro = rubro; }
	public ContratistaDTO getContratista() { return contratista; }
	public String getContratistaNombre() { return contratista == null ? null : contratista.getNombre(); }
	public void setContratista(ContratistaDTO contratista) { this.contratista = contratista; }
	public UbicacionDTO getUbicacion() { return ubicacion; }
	public void setUbicacion(UbicacionDTO ubicacion) { this.ubicacion = ubicacion; }
	public LocalDate getFechaCompromiso() { return fechaCompromiso; }
	public void setFechaCompromiso(LocalDate fechaCompromiso) { this.fechaCompromiso = fechaCompromiso; }
	public LocalDate getFechaCierre() { return fechaCierre; }
	public void setFechaCierre(LocalDate fechaCierre) { this.fechaCierre = fechaCierre; }
	public String getAccionRecomendada() { return accionRecomendada; }
	public void setAccionRecomendada(String accionRecomendada) { this.accionRecomendada = accionRecomendada; }
	public String getComentariosInternos() { return comentariosInternos; }
	public void setComentariosInternos(String comentariosInternos) { this.comentariosInternos = comentariosInternos; }

}
