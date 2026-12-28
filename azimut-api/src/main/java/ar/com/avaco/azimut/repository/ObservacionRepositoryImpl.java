package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;
import java.util.List;

import org.springframework.stereotype.Repository;

import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;
import ar.com.avaco.azimut.domain.Observacion;
import ar.com.avaco.azimut.domain.EstadoObservacion;

@Repository("observacionRepository")
public class ObservacionRepositoryImpl extends NJBaseRepository<Long, Observacion> implements ObservacionRepositoryCustom {
	private final EntityManager em;

	public ObservacionRepositoryImpl(EntityManager entityManager) {
		super(Observacion.class, entityManager);
		this.em = entityManager;
	}

	@Override
	public List<Observacion> findByObraIdAndEstadosSeguimiento(Long obraId) {
		return em.createQuery("select o from Observacion o where o.obra.id = :obraId and o.estado in (:estados) order by o.id", Observacion.class)
				.setParameter("obraId", obraId)
				.setParameter("estados", java.util.Arrays.asList(EstadoObservacion.EN_CORRECCION, EstadoObservacion.RESUELTA))
				.getResultList();
	}

}
