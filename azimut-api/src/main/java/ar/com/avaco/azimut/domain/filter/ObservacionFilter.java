package ar.com.avaco.azimut.domain.filter;

import java.util.ArrayList;
import java.util.List;

import ar.com.avaco.azimut.dto.filter.ObservacionFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class ObservacionFilter extends AbstractFilter {
	private Long idObra;
	private ar.com.avaco.azimut.domain.EstadoObservacion estado;
	private ar.com.avaco.azimut.domain.Prioridad prioridad;
	private Long idRubro;
	private Long idContratista;

	public ObservacionFilter(ObservacionFilterDTO dto) {
		super(dto.getPageSize(), dto.getPage(), dto.getAsc(), dto.getIdx());
		modelMapper.map(dto, this);
		setDistinctRootEntity(true);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filters = new ArrayList<FilterData>();
		if (idObra != null) filters.add(new FilterData("obra.id", idObra, FilterDataType.EQUALS));
		if (estado != null) filters.add(new FilterData("estado", estado, FilterDataType.EQUALS));
		if (prioridad != null) filters.add(new FilterData("prioridad", prioridad, FilterDataType.EQUALS));
		if (idRubro != null) filters.add(new FilterData("rubro.id", idRubro, FilterDataType.EQUALS));
		if (idContratista != null) filters.add(new FilterData("contratista.id", idContratista, FilterDataType.EQUALS));
		return filters;
	}
}
