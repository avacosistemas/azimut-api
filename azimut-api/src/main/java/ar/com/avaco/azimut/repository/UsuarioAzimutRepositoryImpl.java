package ar.com.avaco.azimut.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

import ar.com.avaco.azimut.domain.UsuarioAzimut;
import ar.com.avaco.azimut.domain.filter.UsuarioAzimutFilter;
import ar.com.avaco.fwk.core.component.repository.NJBaseRepository;

@Repository("usuarioAzimutRepository")
public class UsuarioAzimutRepositoryImpl extends NJBaseRepository<Long, UsuarioAzimut> implements UsuarioAzimutRepositoryCustom {

	public UsuarioAzimutRepositoryImpl(EntityManager entityManager) {
		super(UsuarioAzimut.class, entityManager);
	}

	@Override
	public List<UsuarioAzimut> listByPermission(UsuarioAzimutFilter filter) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		StringBuilder query = new StringBuilder("SELECT DISTINCT usuario");
		query.append(buildPermissionFilter(filter, parameters));
		appendOrdering(query, filter.getIdx(), filter.getAsc());

		TypedQuery<UsuarioAzimut> typedQuery = entityManager.createQuery(query.toString(), UsuarioAzimut.class);
		setParameters(typedQuery, parameters);
		if (filter.getRows() != null) {
			typedQuery.setFirstResult(Math.max(filter.getFirst() == null ? 0 : filter.getFirst(), 0));
			typedQuery.setMaxResults(filter.getRows());
		}
		return typedQuery.getResultList();
	}

	@Override
	public long countByPermission(UsuarioAzimutFilter filter) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		StringBuilder query = new StringBuilder("SELECT COUNT(DISTINCT usuario.id)");
		query.append(buildPermissionFilter(filter, parameters));
		TypedQuery<Long> typedQuery = entityManager.createQuery(query.toString(), Long.class);
		setParameters(typedQuery, parameters);
		return typedQuery.getSingleResult();
	}

	private String buildPermissionFilter(UsuarioAzimutFilter filter, Map<String, Object> parameters) {
		StringBuilder query = new StringBuilder(
				" FROM UsuarioAzimut usuario " +
				"JOIN usuario.accesos acceso " +
				"JOIN acceso.perfil perfil " +
				"JOIN perfil.permisos permiso " +
				"WHERE perfil.activo = true AND permiso.activo = true ");

		if (StringUtils.isNotBlank(filter.getPermiso())) {
			query.append("AND UPPER(permiso.codigo) = :permiso ");
			parameters.put("permiso", filter.getPermiso().trim().toUpperCase(Locale.ROOT));
		}
		appendLikeFilter(query, parameters, "LOWER(usuario.username)", "username", filter.getUsername());
		appendLikeFilter(query, parameters, "LOWER(usuario.nombre)", "name", filter.getName());
		appendLikeFilter(query, parameters, "LOWER(usuario.apellido)", "lastname", filter.getLastname());
		appendLikeFilter(query, parameters, "LOWER(usuario.email)", "email", filter.getEmail());
		return query.toString();
	}

	private void appendLikeFilter(StringBuilder query, Map<String, Object> parameters, String property, String name,
			String value) {
		if (StringUtils.isNotBlank(value)) {
			query.append("AND ").append(property).append(" LIKE :").append(name).append(' ');
			parameters.put(name, "%" + value.trim().toLowerCase(Locale.ROOT) + "%");
		}
	}

	private void appendOrdering(StringBuilder query, String idx, Boolean asc) {
		if (StringUtils.isBlank(idx) || asc == null) {
			return;
		}

		Map<String, String> sortableFields = new HashMap<String, String>();
		sortableFields.put("id", "usuario.id");
		sortableFields.put("username", "usuario.username");
		sortableFields.put("name", "usuario.nombre");
		sortableFields.put("nombre", "usuario.nombre");
		sortableFields.put("lastname", "usuario.apellido");
		sortableFields.put("apellido", "usuario.apellido");
		sortableFields.put("email", "usuario.email");
		sortableFields.put("admin", "usuario.admin");
		sortableFields.put("enabled", "usuario.bloqueado");
		sortableFields.put("tipoUsuario", "usuario.tipoUsuario");

		List<String> orderBy = new ArrayList<String>();
		for (String field : idx.split(",")) {
			String sortField = field.trim();
			String property = sortableFields.get(sortField);
			if (property != null && !orderBy.contains(property)) {
				boolean fieldAsc = "enabled".equals(sortField) ? !asc : asc;
				orderBy.add(property + (fieldAsc ? " ASC" : " DESC"));
			}
		}
		if (!orderBy.isEmpty()) {
			query.append("ORDER BY ").append(String.join(", ", orderBy));
		}
	}

	private void setParameters(TypedQuery<?> query, Map<String, Object> parameters) {
		for (Map.Entry<String, Object> parameter : parameters.entrySet()) {
			query.setParameter(parameter.getKey(), parameter.getValue());
		}
	}
}
