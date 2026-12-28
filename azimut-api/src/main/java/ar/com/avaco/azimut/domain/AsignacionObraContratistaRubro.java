package ar.com.avaco.azimut.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.hibernate.annotations.GenericGenerator;

import ar.com.avaco.fwk.core.domain.AuditableEntity;

@Entity
@Table(name = "OBRA_CONTRATISTA_RUBRO", uniqueConstraints = @UniqueConstraint(name = "UK_OBRA_CONT_RUBRO", columnNames = { "ID_OBRA", "ID_CONTRATISTA", "ID_RUBRO" }))
public class AsignacionObraContratistaRubro extends AuditableEntity<Long> {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "OBRA_CONT_RUBRO_SEQ")
	@GenericGenerator(name = "OBRA_CONT_RUBRO_SEQ", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@org.hibernate.annotations.Parameter(name = "sequence_name", value = "OBRA_CONT_RUBRO_SEQ"),
			@org.hibernate.annotations.Parameter(name = "initial_value", value = "1"),
			@org.hibernate.annotations.Parameter(name = "increment_size", value = "1") })
	@Column(name = "ID_ASIGNACION", unique = true, nullable = false)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_OBRA", nullable = false)
	private Obra obra;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_CONTRATISTA", nullable = false)
	private Contratista contratista;

	@ManyToOne(optional = false)
	@JoinColumn(name = "ID_RUBRO", nullable = false)
	private Rubro rubro;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Obra getObra() { return obra; }
	public void setObra(Obra obra) { this.obra = obra; }
	public Contratista getContratista() { return contratista; }
	public void setContratista(Contratista contratista) { this.contratista = contratista; }
	public Rubro getRubro() { return rubro; }
	public void setRubro(Rubro rubro) { this.rubro = rubro; }
}
