package ar.com.avaco.azimut.service;

import javax.annotation.Resource;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.Observacion;
import ar.com.avaco.azimut.repository.ObservacionRepository;

@Transactional
@Service("observacionService")
public class ObservacionServiceImpl extends NJBaseService<Long, Observacion, ObservacionRepository> implements ObservacionService {
	@Override
	public List<Observacion> findByObraIdAndEstadosSeguimiento(Long obraId) {
		return this.repository.findByObraIdAndEstadosSeguimiento(obraId);
	}

	@Resource(name = "observacionRepository")
	void setRepository(ObservacionRepository observacionRepository) {
		this.repository = observacionRepository;
	}

}
