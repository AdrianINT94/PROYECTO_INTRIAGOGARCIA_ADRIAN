package base.model;

import java.time.LocalDate;
import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name ="TRATAMIENTOS")
public class Tratamiento {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="id_tratamiento")
	private Long id;
	@Column(name ="nombre",nullable = false,length=150)
	private String nombre;
	@Column(name="fecha_inicio")
	private LocalDate fechainicio;
	@Column(name = "informe",length =1000)
	private String informe;
	@Column (name ="consentimiento",nullable = false)
	private boolean consentimiento = false;
	
	@ManyToOne (fetch = FetchType.LAZY)
	@JoinColumn (name ="id_paciente" ,nullable = false)
	private Paciente paciente;
	
	@OneToMany(mappedBy ="tratamiento",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private ArrayList<Cita> listacitas= new ArrayList<Cita>();
	public Tratamiento() {
		
	}

	public Tratamiento(Long id, String nombre, LocalDate fechainicio, boolean consentimiento) {
		this.id = id;
		this.nombre = nombre;
		this.fechainicio = fechainicio;
		this.consentimiento = consentimiento;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public LocalDate getFechainicio() {
		return fechainicio;
	}


	public void setFechainicio(LocalDate fechainicio) {
		this.fechainicio = fechainicio;
	}


	public boolean isConsentimiento() {
		return consentimiento;
	}


	public void setConsentimiento(boolean consentimiento) {
		this.consentimiento = consentimiento;
	}
	//añadir cita
	public void añadircita(Cita cita) {
		this.listacitas.add(cita);
	}
	
	public ArrayList<Cita> getListacitas() {
		return listacitas;
	}
	
	
	public String getInforme() {
		return informe;
	}

	public void setInforme(String informe) {
		this.informe = informe;
	}
	

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	@Override
	public String toString() {
		return "Tratamientos [id=" + id + ", nombre=" + nombre + ", fechainicio=" + fechainicio + ", consentimiento="
				+ consentimiento + "]";
	}
	
	
	
	
}
