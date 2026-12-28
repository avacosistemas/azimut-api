package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.ObservacionHistorial;
import ar.com.avaco.azimut.repository.ObservacionHistorialRepository;

@Transactional
@Service("observacionHistorialService")
public class ObservacionHistorialServiceImpl extends NJBaseService<Long, ObservacionHistorial, ObservacionHistorialRepository> implements ObservacionHistorialService {

	@Resource(name = "observacionHistorialRepository")
	void setRepository(ObservacionHistorialRepository observacionHistorialRepository) {
		this.repository = observacionHistorialRepository;
	}

}
