package ar.com.avaco.azimut.epservice;

import javax.annotation.Resource;

import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.com.avaco.azimut.domain.AsignacionObraContratistaRubro;
import ar.com.avaco.azimut.dto.AsignacionObraContratistaRubroDTO;
import ar.com.avaco.azimut.dto.AsignacionObraContratistaRubroPostPutDTO;
import ar.com.avaco.azimut.service.ContratistaService;
import ar.com.avaco.azimut.service.ObraService;
import ar.com.avaco.azimut.service.RubroService;
import ar.com.avaco.azimut.service.AsignacionObraContratistaRubroService;
import ar.com.avaco.fwk.core.component.epservice.CRUDAuditableEPBaseService;
import ar.com.avaco.fwk.core.exception.BusinessException;

@Transactional
@Service("asignacionObraContratistaRubroEPService")
public class AsignacionObraContratistaRubroEPServiceImpl extends CRUDAuditableEPBaseService<Long, AsignacionObraContratistaRubroDTO, AsignacionObraContratistaRubro, AsignacionObraContratistaRubroService>
		implements AsignacionObraContratistaRubroEPService {
	@Resource(name = "obraService")
	private ObraService obraService;

	@Resource(name = "contratistaService")
	private ContratistaService contratistaService;

	@Resource(name = "rubroService")
	private RubroService rubroService;

	public AsignacionObraContratistaRubroEPServiceImpl() {
		super(AsignacionObraContratistaRubro.class, AsignacionObraContratistaRubroDTO.class);
	}

	@Override
	public void create(AsignacionObraContratistaRubroPostPutDTO dto) throws BusinessException {
		if (dto.getIdObra() == null || dto.getIdRubro() == null || dto.getIdContratista() == null) {
			throw new BusinessException("La obra, el rubro y el contratista son obligatorios.");
		}

		AsignacionObraContratistaRubro asignacion = new AsignacionObraContratistaRubro();
		var obra = obraService.get(dto.getIdObra());
		var rubro = rubroService.get(dto.getIdRubro());
		var contratista = contratistaService.get(dto.getIdContratista());
		if (contratista.getRubros().stream().noneMatch(r -> Objects.equals(r.getId(), rubro.getId()))) {
			throw new BusinessException("El contratista seleccionado no está asociado al rubro indicado.");
		}
		asignacion.setObra(obra);
		asignacion.setRubro(rubro);
		asignacion.setContratista(contratista);
		this.service.save(asignacion);
	}

	@Override
	@Resource(name = "asignacionObraContratistaRubroService")
	protected void setService(AsignacionObraContratistaRubroService service) {
		this.service = service;
	}
}
