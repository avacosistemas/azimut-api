package ar.com.avaco.azimut.domain.filter;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import ar.com.avaco.azimut.dto.filter.UsuarioClienteFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;
import ar.com.avaco.fwk.core.domain.filter.FilterData;
import ar.com.avaco.fwk.core.domain.filter.FilterDataType;

public class UsuarioClienteFilter extends AbstractFilter {

	private Long idCliente;

	private String nombre;

	public UsuarioClienteFilter() {
	}

	public UsuarioClienteFilter(UsuarioClienteFilterDTO usuarioClienteFilterDTO) {
		super(usuarioClienteFilterDTO.getPageSize(), usuarioClienteFilterDTO.getPage(),
				usuarioClienteFilterDTO.getAsc(), usuarioClienteFilterDTO.getIdx());
		modelMapper.map(usuarioClienteFilterDTO, this);
	}

	@Override
	public List<FilterData> getFilterDatas() {
		List<FilterData> filterDatas = new ArrayList<FilterData>();
		if (idCliente != null)
			filterDatas.add(new FilterData("cliente.id", idCliente, FilterDataType.EQUALS));
		if (StringUtils.isNotBlank(nombre))
			filterDatas.add(new FilterData("nombre", nombre, FilterDataType.LIKE));
		return filterDatas;
	}

	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}
