package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Contratista;
import ar.com.avaco.azimut.repository.ContratistaRepository;
import ar.com.avaco.fwk.core.component.service.NJBaseService;

@Transactional
@Service("contratistaService")
public class ContratistaServiceImpl extends NJBaseService<Long, Contratista, ContratistaRepository> implements ContratistaService {
	@Resource(name = "contratistaRepository")
	void setRepository(ContratistaRepository repository) {
		this.repository = repository;
	}
}
