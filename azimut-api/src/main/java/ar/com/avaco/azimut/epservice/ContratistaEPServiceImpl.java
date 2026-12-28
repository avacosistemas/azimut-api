package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Contratista;
import ar.com.avaco.azimut.dto.ContratistaDTO;
import ar.com.avaco.azimut.service.ContratistaService;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("contratistaEPService")
public class ContratistaEPServiceImpl extends CRUDAuditableEPBaseService<Long, ContratistaDTO, Contratista, ContratistaService>
		implements ContratistaEPService {
	public ContratistaEPServiceImpl() {
		super(Contratista.class, ContratistaDTO.class);
	}

	@Override
	@Resource(name = "contratistaService")
	protected void setService(ContratistaService service) {
		this.service = service;
	}
}
