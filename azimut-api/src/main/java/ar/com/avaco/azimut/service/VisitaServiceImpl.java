package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.Visita;
import ar.com.avaco.azimut.repository.VisitaRepository;

@Transactional
@Service("visitaService")
public class VisitaServiceImpl extends NJBaseService<Long, Visita, VisitaRepository> implements VisitaService {

	@Resource(name = "visitaRepository")
	void setRepository(VisitaRepository visitaRepository) {
		this.repository = visitaRepository;
	}

}
