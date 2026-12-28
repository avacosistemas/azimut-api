package ar.com.avaco.azimut.service;

import javax.annotation.Resource;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.Obra;
import ar.com.avaco.azimut.repository.ObraRepository;

@Transactional
@Service("obraService")
public class ObraServiceImpl extends NJBaseService<Long, Obra, ObraRepository> implements ObraService {

	@Resource(name = "obraRepository")
	void setRepository(ObraRepository obraRepository) {
		this.repository = obraRepository;
	}

	@Override
	public List<Obra> findAllActivasOrdenadasPorNombre() {
		return this.repository.findAllActivasOrdenadasPorNombre();
	}

}
