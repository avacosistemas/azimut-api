package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Nivel;
import ar.com.avaco.azimut.service.NivelService;
import ar.com.avaco.azimut.dto.NivelDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDEPBaseService;

@Transactional
@Service("nivelEPService")
public class NivelEPServiceImpl extends CRUDEPBaseService<Long, NivelDTO, Nivel, NivelService>
		implements NivelEPService {

	public NivelEPServiceImpl() {
		super(Nivel.class, NivelDTO.class);
	}

	@Override
	@Resource(name = "nivelService")
	protected void setService(NivelService service) {
		this.service = service;
	}

}