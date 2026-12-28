package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Rubro;
import ar.com.avaco.azimut.service.RubroService;
import ar.com.avaco.azimut.dto.RubroDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("rubroEPService")
public class RubroEPServiceImpl extends CRUDAuditableEPBaseService<Long, RubroDTO, Rubro, RubroService>
		implements RubroEPService {

	public RubroEPServiceImpl() {
		super(Rubro.class, RubroDTO.class);
	}

	@Override
	@Resource(name = "rubroService")
	protected void setService(RubroService service) {
		this.service = service;
	}

}