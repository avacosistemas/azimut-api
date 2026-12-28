package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Foto;
import ar.com.avaco.azimut.repository.FotoRepository;
import ar.com.avaco.fwk.core.component.service.NJBaseService;

@Transactional
@Service("fotoService")
public class FotoServiceImpl extends NJBaseService<Long, Foto, FotoRepository> implements FotoService {
	@Resource(name = "fotoRepository")
	void setRepository(FotoRepository repository) {
		this.repository = repository;
	}
}
