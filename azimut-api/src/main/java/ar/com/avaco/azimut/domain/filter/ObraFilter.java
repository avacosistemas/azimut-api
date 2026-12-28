package ar.com.avaco.azimut.domain.filter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import ar.com.avaco.azimut.domain.EstadoObra;
import ar.com.avaco.azimut.dto.filter.ObraFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class ObraFilter extends AbstractFilter {

	private String codigo;

	private String nombre;

	private Long idCliente;

	private EstadoObra estado;

	private Long idInspector;

	private Long idDirector;

	private LocalDate fechaDesde;

	private LocalDate fechaHasta;

	private String tipoFecha;

	public ObraFilter() {
		// TODO Auto-generated constructor stub
	}

	public ObraFilter(ObraFilterDTO obraFilterDTO) {
		super(obraFilterDTO.getPageSize(), obraFilterDTO.getPage(), obraFilterDTO.getAsc(), obraFilterDTO.getIdx());
		modelMapper.map(obraFilterDTO, this);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filterDatas = new ArrayList<FilterData>();
		if (StringUtils.isNotBlank(codigo))
			filterDatas.add(new FilterData("codigo", codigo, FilterDataType.LIKE));
		if (StringUtils.isNotBlank(nombre))
			filterDatas.add(new FilterData("nombre", nombre, FilterDataType.LIKE));
		if (idCliente != null)
			filterDatas.add(new FilterData("cliente.id", idCliente, FilterDataType.EQUALS));
		if (estado != null)
			filterDatas.add(new FilterData("estado", estado, FilterDataType.EQUALS));
		return filterDatas;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public EstadoObra getEstado() {
		return estado;
	}

	public void setEstado(EstadoObra estado) {
		this.estado = estado;
	}

	public Long getIdInspector() {
		return idInspector;
	}

	public void setIdInspector(Long idInspector) {
		this.idInspector = idInspector;
	}

	public Long getIdDirector() {
		return idDirector;
	}

	public void setIdDirector(Long idDirector) {
		this.idDirector = idDirector;
	}

	public LocalDate getFechaDesde() {
		return fechaDesde;
	}

	public void setFechaDesde(LocalDate fechaDesde) {
		this.fechaDesde = fechaDesde;
	}

	public LocalDate getFechaHasta() {
		return fechaHasta;
	}

	public void setFechaHasta(LocalDate fechaHasta) {
		this.fechaHasta = fechaHasta;
	}

	public String getTipoFecha() {
		return tipoFecha;
	}

	public void setTipoFecha(String tipoFecha) {
		this.tipoFecha = tipoFecha;
	}

}
