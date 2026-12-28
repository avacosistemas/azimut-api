package ar.com.avaco.azimut.domain.filter;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import ar.com.avaco.azimut.dto.filter.ClienteFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class ClienteFilter extends AbstractFilter {

	private String name;

	public ClienteFilter() {
	}

	public ClienteFilter(ClienteFilterDTO clienteFilterDTO) {
		super(clienteFilterDTO.getPageSize(), clienteFilterDTO.getPage(), clienteFilterDTO.getAsc(),
				clienteFilterDTO.getIdx());
		modelMapper.map(clienteFilterDTO, this);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filterDatas = new ArrayList<FilterData>();
		if (StringUtils.isNotBlank(name))
			filterDatas.add(new FilterData("nombre", name, FilterDataType.LIKE));
		return filterDatas;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
