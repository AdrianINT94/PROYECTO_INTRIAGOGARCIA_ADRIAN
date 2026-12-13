package base.model;

import java.util.ArrayList;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;


@Entity
@Table(name ="historiales")
public class Historial {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="num_historia")
	private Long id;
	@Transient
	private Long numerohistorial;
	@Column(name ="descripcion",columnDefinition ="TEXT")
	private String descripcion;
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="id_paciente",nullable = false, unique = true)
	private Paciente paciente;
	@Transient
	private ArrayList<Alergia>listalergias= new ArrayList<Alergia>();
	
	public Historial() {
	}

	public Historial(Long id, Long numerohistorial, String descripcion) {
		
		this.id = id;
		this.numerohistorial = numerohistorial;
		this.descripcion = descripcion;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getNumerohistorial() {
		return numerohistorial;
	}

	public void setNumerohistorial(Long numerohistorial) {
		this.numerohistorial = numerohistorial;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public void añadirAlergia(Alergia alergia) {
		this.listalergias.add(alergia);
	}
	
	public ArrayList<Alergia> getListalergias() {
		return listalergias;
	}
	

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	@Override
	public String toString() {
		return "Historial [id=" + id + ", numerohistorial=" + numerohistorial + ", descripcion=" + descripcion + "]";
	}
	
	
}
