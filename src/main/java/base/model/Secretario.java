package base.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name="SECRETARIA")
@PrimaryKeyJoinColumn(name="id_empleado")
public class Secretario extends Empleado{
	
	@Column(name ="anios_experiencia",nullable = false)
	private int aniosExperiencia;
	
	public Secretario() {
		super();
	}

	public Secretario(Long id, String nombre, String apellidos, String telefono, String nif, String direccion,
			String email, int aniosExperiencia) {
		super(id, nombre, apellidos, telefono, nif, direccion, email);
		this.aniosExperiencia=aniosExperiencia;
	}

	public int getAniosExperiencia() {
		return aniosExperiencia;
	}

	public void setAniosExperiencia(int aniosExperiencia) {
		this.aniosExperiencia = aniosExperiencia;
	}
	
	//metodos 
	public Paciente registrarPaciente(Paciente paciente) {
		return paciente;
	}
	public Cita registrarCita(Cita cita) {
		return cita;
	}

	@Override
	public String toString() {
		return "Secretario ["+super.toString() +"aniosExperiencia=" +aniosExperiencia+ "]";
	}

		
}
