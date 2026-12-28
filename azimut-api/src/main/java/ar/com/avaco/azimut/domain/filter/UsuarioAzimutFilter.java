package ar.com.avaco.azimut.domain.filter;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import ar.com.avaco.azimut.dto.filter.UsuarioAzimutFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class UsuarioAzimutFilter extends AbstractFilter {
	private String username;
	private String name;
	private String lastname;
	private String email;
	private String permiso;

	public UsuarioAzimutFilter(UsuarioAzimutFilterDTO dto) {
		super(dto.getPageSize(), dto.getPage(), dto.getAsc(), dto.getIdx());
		modelMapper.map(dto, this);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filters = new ArrayList<FilterData>();
		if (StringUtils.isNotBlank(username)) filters.add(new FilterData("username", username, FilterDataType.LIKE));
		if (StringUtils.isNotBlank(name)) filters.add(new FilterData("nombre", name, FilterDataType.LIKE));
		if (StringUtils.isNotBlank(lastname)) filters.add(new FilterData("apellido", lastname, FilterDataType.LIKE));
		if (StringUtils.isNotBlank(email)) filters.add(new FilterData("email", email, FilterDataType.LIKE));
		return filters;
	}

	public String getUsername() { return username; }
	public String getName() { return name; }
	public String getLastname() { return lastname; }
	public String getEmail() { return email; }
	public String getPermiso() { return permiso; }
}
