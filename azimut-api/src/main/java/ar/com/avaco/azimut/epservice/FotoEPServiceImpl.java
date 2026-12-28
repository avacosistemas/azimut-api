package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Foto;
import ar.com.avaco.azimut.dto.FotoDTO;
import ar.com.avaco.azimut.service.FotoService;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("fotoEPService")
public class FotoEPServiceImpl extends CRUDAuditableEPBaseService<Long, FotoDTO, Foto, FotoService> implements FotoEPService {
	public FotoEPServiceImpl() {
		super(Foto.class, FotoDTO.class);
	}

	@Override
	@Resource(name = "fotoService")
	protected void setService(FotoService service) {
		this.service = service;
	}
}
