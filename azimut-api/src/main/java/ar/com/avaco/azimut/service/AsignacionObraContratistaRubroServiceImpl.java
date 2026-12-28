package ar.com.avaco.azimut.service;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.AsignacionObraContratistaRubro;
import ar.com.avaco.azimut.repository.AsignacionObraContratistaRubroRepository;
import ar.com.avaco.fwk.core.component.service.NJBaseService;

@Transactional
@Service("asignacionObraContratistaRubroService")
public class AsignacionObraContratistaRubroServiceImpl extends NJBaseService<Long, AsignacionObraContratistaRubro, AsignacionObraContratistaRubroRepository> implements AsignacionObraContratistaRubroService {
	@Resource(name = "asignacionObraContratistaRubroRepository")
	void setRepository(AsignacionObraContratistaRubroRepository repository) {
		this.repository = repository;
	}
}
