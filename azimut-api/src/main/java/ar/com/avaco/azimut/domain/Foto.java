package ar.com.avaco.azimut.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import ar.com.avaco.fwk.core.domain.AuditableEntity;

@Entity
@Table(name = "FOTO_OBSERVACION")
public class Foto extends AuditableEntity<Long> {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "FOTO_OBSERVACION_SEQ")
	@GenericGenerator(name = "FOTO_OBSERVACION_SEQ", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@org.hibernate.annotations.Parameter(name = "sequence_name", value = "FOTO_OBSERVACION_SEQ"),
			@org.hibernate.annotations.Parameter(name = "initial_value", value = "1"),
			@org.hibernate.annotations.Parameter(name = "increment_size", value = "1") })
	@Column(name = "ID_FOTO", unique = true, nullable = false)
	private Long id;

	@Column(name = "PATH", nullable = false)
	private String path;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getPath() { return path; }
	public void setPath(String path) { this.path = path; }
}
