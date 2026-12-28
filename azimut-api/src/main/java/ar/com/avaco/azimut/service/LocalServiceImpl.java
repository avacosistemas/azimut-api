package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Local;
import ar.com.avaco.azimut.repository.LocalRepository;
import ar.com.avaco.fwk.core.component.service.NJBaseService;

@Transactional
@Service("localService")
public class LocalServiceImpl extends NJBaseService<Long, Local, LocalRepository> implements LocalService {
	@Resource(name = "localRepository")
	void setRepository(LocalRepository localRepository) {
		this.repository = localRepository;
	}
}
