package ar.com.avaco.azimut.domain.filter;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import ar.com.avaco.azimut.dto.filter.ContratistaFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class ContratistaFilter extends AbstractFilter {

	private String name;
	private String email;
	private String telefono;
	private String domicilio;
	private Long idRubro;

	public ContratistaFilter() {
	}

	public ContratistaFilter(ContratistaFilterDTO contratistaFilterDTO) {
		super(contratistaFilterDTO.getPageSize(), contratistaFilterDTO.getPage(), contratistaFilterDTO.getAsc(),
				contratistaFilterDTO.getIdx());
		modelMapper.map(contratistaFilterDTO, this);
		setDistinctRootEntity(true);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filterDatas = new ArrayList<FilterData>();
		if (StringUtils.isNotBlank(name))
			filterDatas.add(new FilterData("nombre", name, FilterDataType.LIKE));
		if (StringUtils.isNotBlank(email))
			filterDatas.add(new FilterData("email", email, FilterDataType.LIKE));
		if (StringUtils.isNotBlank(telefono))
			filterDatas.add(new FilterData("telefono", telefono, FilterDataType.LIKE));
		if (StringUtils.isNotBlank(domicilio))
			filterDatas.add(new FilterData("domicilio", domicilio, FilterDataType.LIKE));
		if (idRubro != null)
			filterDatas.add(new FilterData("rubros.id", idRubro, FilterDataType.EQUALS));
		return filterDatas;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getIdRubro() {
		return idRubro;
	}

	public void setIdRubro(Long idRubro) {
		this.idRubro = idRubro;
	}
}
