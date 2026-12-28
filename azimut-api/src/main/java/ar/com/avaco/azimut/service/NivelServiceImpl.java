package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.Nivel;
import ar.com.avaco.azimut.repository.NivelRepository;

@Transactional
@Service("nivelService")
public class NivelServiceImpl extends NJBaseService<Long, Nivel, NivelRepository> implements NivelService {

	@Resource(name = "nivelRepository")
	void setRepository(NivelRepository nivelRepository) {
		this.repository = nivelRepository;
	}

}
