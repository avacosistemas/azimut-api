package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Sector;
import ar.com.avaco.azimut.service.SectorService;
import ar.com.avaco.azimut.dto.SectorDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("sectorEPService")
public class SectorEPServiceImpl extends CRUDAuditableEPBaseService<Long, SectorDTO, Sector, SectorService>
		implements SectorEPService {

	public SectorEPServiceImpl() {
		super(Sector.class, SectorDTO.class);
	}

	@Override
	@Resource(name = "sectorService")
	protected void setService(SectorService service) {
		this.service = service;
	}

}