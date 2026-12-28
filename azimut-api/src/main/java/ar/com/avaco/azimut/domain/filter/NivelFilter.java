package ar.com.avaco.azimut.domain.filter;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import ar.com.avaco.azimut.dto.filter.NivelFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class NivelFilter extends AbstractFilter {

	private String nombre;

	public NivelFilter() {
	}

	public NivelFilter(NivelFilterDTO nivelFilterDTO) {
		super(nivelFilterDTO.getPageSize(), nivelFilterDTO.getPage(), nivelFilterDTO.getAsc(), nivelFilterDTO.getIdx());
		modelMapper.map(nivelFilterDTO, this);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> fd = new ArrayList<FilterData>();
		if (StringUtils.isNotBlank(nombre)) {
			fd.add(new FilterData("nombre", nombre, FilterDataType.LIKE));
		}
		return fd;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}