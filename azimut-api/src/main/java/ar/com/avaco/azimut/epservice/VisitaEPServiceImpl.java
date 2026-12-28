package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Visita;
import ar.com.avaco.azimut.service.VisitaService;
import ar.com.avaco.azimut.dto.VisitaDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("visitaEPService")
public class VisitaEPServiceImpl extends CRUDAuditableEPBaseService<Long, VisitaDTO, Visita, VisitaService>
		implements VisitaEPService {

	public VisitaEPServiceImpl() {
		super(Visita.class, VisitaDTO.class);
	}

	@Override
	@Resource(name = "visitaService")
	protected void setService(VisitaService service) {
		this.service = service;
	}

}