package ar.com.avaco.azimut.domain.filter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ar.com.avaco.azimut.dto.filter.VisitaFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class VisitaFilter extends AbstractFilter {
	private LocalDate fechaDesde;
	private LocalDate fechaHasta;
	private Long idObra;
	private Long idInspector;

	public VisitaFilter(VisitaFilterDTO dto) {
		super(dto.getPageSize(), dto.getPage(), dto.getAsc(), dto.getIdx());
		modelMapper.map(dto, this);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filters = new ArrayList<FilterData>();
		if (fechaDesde != null) filters.add(new FilterData("fecha", fechaDesde, FilterDataType.EQUALS_MORE_THAN));
		if (fechaHasta != null) filters.add(new FilterData("fecha", fechaHasta, FilterDataType.EQUALS_LESS_THAN));
		if (idObra != null) filters.add(new FilterData("obra.id", idObra, FilterDataType.EQUALS));
		if (idInspector != null) filters.add(new FilterData("inspector.id", idInspector, FilterDataType.EQUALS));
		return filters;
	}
}
