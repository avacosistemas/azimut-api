package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.ObservacionHistorial;
import ar.com.avaco.azimut.service.ObservacionHistorialService;
import ar.com.avaco.azimut.dto.ObservacionHistorialDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("observacionHistorialEPService")
public class ObservacionHistorialEPServiceImpl extends CRUDAuditableEPBaseService<Long, ObservacionHistorialDTO, ObservacionHistorial, ObservacionHistorialService>
		implements ObservacionHistorialEPService {

	public ObservacionHistorialEPServiceImpl() {
		super(ObservacionHistorial.class, ObservacionHistorialDTO.class);
	}

	@Override
	@Resource(name = "observacionHistorialService")
	protected void setService(ObservacionHistorialService service) {
		this.service = service;
	}

}