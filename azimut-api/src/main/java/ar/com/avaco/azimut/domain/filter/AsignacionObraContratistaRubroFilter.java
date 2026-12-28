package ar.com.avaco.azimut.domain.filter;

import java.util.ArrayList;
import java.util.List;

import ar.com.avaco.azimut.dto.filter.AsignacionObraContratistaRubroFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class AsignacionObraContratistaRubroFilter extends AbstractFilter {

	private Long idObra;

	public AsignacionObraContratistaRubroFilter(AsignacionObraContratistaRubroFilterDTO dto) {
		super(dto.getPageSize(), dto.getPage(), dto.getAsc(), dto.getIdx());
		this.idObra = dto.getIdObra();
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filterDatas = new ArrayList<>();
		if (idObra != null) {
			filterDatas.add(new FilterData("obra.id", idObra, FilterDataType.EQUALS));
		}
		return filterDatas;
	}
}
