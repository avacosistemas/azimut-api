package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.Rubro;
import ar.com.avaco.azimut.repository.RubroRepository;

@Transactional
@Service("rubroService")
public class RubroServiceImpl extends NJBaseService<Long, Rubro, RubroRepository> implements RubroService {

	@Resource(name = "rubroRepository")
	void setRepository(RubroRepository rubroRepository) {
		this.repository = rubroRepository;
	}

}
