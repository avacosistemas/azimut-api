package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import ar.com.avaco.azimut.domain.AsignacionObraContratistaRubro;
import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;

@Repository("asignacionObraContratistaRubroRepository")
public class AsignacionObraContratistaRubroRepositoryImpl extends NJBaseRepository<Long, AsignacionObraContratistaRubro> implements AsignacionObraContratistaRubroRepositoryCustom {
	public AsignacionObraContratistaRubroRepositoryImpl(EntityManager entityManager) {
		super(AsignacionObraContratistaRubro.class, entityManager);
	}
}
