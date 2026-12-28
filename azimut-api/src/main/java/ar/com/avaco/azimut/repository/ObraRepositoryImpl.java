package ar.com.avaco.azimut.repository;

import javax.persistence.EntityManager;
import java.util.List;

import org.springframework.stereotype.Repository;

import ar.com.avaco.azimut.domain.Obra;
import ar.com.avaco.azimut.domain.EstadoObra;
import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;

@Repository("obraRepository")
public class ObraRepositoryImpl extends NJBaseRepository<Long, Obra> implements ObraRepositoryCustom {
	private final EntityManager em;

	public ObraRepositoryImpl(EntityManager entityManager) {
		super(Obra.class, entityManager);
		this.em = entityManager;
	}

	@Override
	public List<Obra> findAllActivasOrdenadasPorNombre() {
		return em.createQuery("select o from Obra o where o.estado = :estado order by o.nombre", Obra.class)
				.setParameter("estado", EstadoObra.ACTIVA).getResultList();
	}

}
