package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.fwk.core.component.service.NJBaseService;
import ar.com.avaco.azimut.domain.Sector;
import ar.com.avaco.azimut.repository.SectorRepository;

@Transactional
@Service("sectorService")
public class SectorServiceImpl extends NJBaseService<Long, Sector, SectorRepository> implements SectorService {

	@Resource(name = "sectorRepository")
	void setRepository(SectorRepository sectorRepository) {
		this.repository = sectorRepository;
	}

}
