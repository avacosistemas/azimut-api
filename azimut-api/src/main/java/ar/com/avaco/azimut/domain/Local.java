package ar.com.avaco.azimut.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import ar.com.avaco.fwk.core.domain.AuditableEntity;

@Entity
@Table(name = "LOCAL")
public class Local extends AuditableEntity<Long> {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "LOCAL_SEQ")
	@GenericGenerator(name = "LOCAL_SEQ", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@org.hibernate.annotations.Parameter(name = "sequence_name", value = "LOCAL_SEQ"),
			@org.hibernate.annotations.Parameter(name = "initial_value", value = "1"),
			@org.hibernate.annotations.Parameter(name = "increment_size", value = "1") })
	@Column(name = "ID_LOCAL", unique = true, nullable = false)
	private Long id;

	@Column(name = "CODIGO", nullable = false, unique = true)
	private String codigo;

	@Column(name = "DENOMINACION", nullable = false)
	private String denominacion;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }
	public String getDenominacion() { return denominacion; }
	public void setDenominacion(String denominacion) { this.denominacion = denominacion; }
}
