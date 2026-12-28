package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.Observacion;
import ar.com.avaco.azimut.service.ObservacionService;
import java.util.List;
import java.util.stream.Collectors;
import ar.com.avaco.azimut.dto.ObservacionDTO;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;

@Transactional
@Service("observacionEPService")
public class ObservacionEPServiceImpl extends CRUDAuditableEPBaseService<Long, ObservacionDTO, Observacion, ObservacionService>
		implements ObservacionEPService {

	public ObservacionEPServiceImpl() {
		super(Observacion.class, ObservacionDTO.class);
	}

	@Override
	@Resource(name = "observacionService")
	protected void setService(ObservacionService service) {
		this.service = service;
	}

	@Override
	public List<ObservacionDTO> listByObraIdAndEstadosSeguimiento(Long obraId) {
		return this.service.findByObraIdAndEstadosSeguimiento(obraId).stream()
				.map(observacion -> this.modelMapper.map(observacion, ObservacionDTO.class))
				.collect(Collectors.toList());
	}

}
