package ar.com.avaco.azimut.dto.filter;

import ar.com.avaco.fwk.core.component.dto.filter.SortPageDTO;

public class ClienteFilterDTO extends SortPageDTO {

	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
