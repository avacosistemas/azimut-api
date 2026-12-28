package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Local;
import ar.com.avaco.azimut.dto.LocalDTO;
import ar.com.avaco.azimut.service.LocalService;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("localEPService")
public class LocalEPServiceImpl extends CRUDAuditableEPBaseService<Long, LocalDTO, Local, LocalService>
		implements LocalEPService {
	public LocalEPServiceImpl() {
		super(Local.class, LocalDTO.class);
	}

	@Override
	@Resource(name = "localService")
	protected void setService(LocalService service) {
		this.service = service;
	}
}
