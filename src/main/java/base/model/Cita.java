package base.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;




@Entity
@Table(name="citas")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name="tipo_cita",discriminatorType = DiscriminatorType.STRING)

public class Cita {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="id_cita")
	private Long id;
	@Column(name ="fecha_hora" , nullable = false)
	private LocalDateTime fechaHora;
	@Column(name="anotacion")
	private String anotacion;
	
	@ManyToOne(fetch= FetchType.LAZY)
	@JoinColumn(name = "id_tratamiento",nullable = false)
	private Tratamiento tratamiento;
	
	public Cita() {
	}

	public Cita(Long id, LocalDateTime fechaHora, String anotacion) {
		super();
		this.id = id;
		this.fechaHora = fechaHora;
		this.anotacion = anotacion;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(LocalDateTime fechaHora) {
		this.fechaHora = fechaHora;
	}

	public String getAnotacion() {
		return anotacion;
	}

	public void setAnotacion(String anotacion) {
		this.anotacion = anotacion;
	}

	
	public Tratamiento getTratamiento() {
		return tratamiento;
	}

	public void setTratamiento(Tratamiento tratamiento) {
		this.tratamiento = tratamiento;
	}

	@Override
	public String toString() {
	    return "Cita [id=" + id + ", fechaHora=" + fechaHora
	            + ", anotacion=" + anotacion + "]";

	
	}
	
}
