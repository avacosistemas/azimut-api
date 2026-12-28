package ar.com.avaco.azimut.domain.filter;

import ar.com.avaco.azimut.dto.filter.UsuarioContratistaFilterDTO;
import ar.com.avaco.fwk.core.domain.filter.AbstractFilter;

public class UsuarioContratistaFilter extends AbstractFilter {

	public UsuarioContratistaFilter() {
	}

	public UsuarioContratistaFilter(UsuarioContratistaFilterDTO usuarioContratistaFilterDTO) {
		super(usuarioContratistaFilterDTO.getPageSize(), usuarioContratistaFilterDTO.getPage(),
				usuarioContratistaFilterDTO.getAsc(), usuarioContratistaFilterDTO.getIdx());
		modelMapper.map(usuarioContratistaFilterDTO, this);
	}

}