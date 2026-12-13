package base.model;


import java.util.ArrayList;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;


@Entity
@Table(name ="CIRUJANOS")
@PrimaryKeyJoinColumn(name = "id_empleado")
public class Cirujano extends Empleado{
	
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "CIRUJANO_ESPECIALIDAD",
	joinColumns = @JoinColumn(name ="id_empleado"),
	inverseJoinColumns = @JoinColumn(name ="id_especialidad"))
	private ArrayList<Especialidad> especialidades;
	
	public Cirujano() {
		this.especialidades=new ArrayList<Especialidad>();
		
		
	}

	public Cirujano(Long id, String nombre, String apellidos, String telefono, String nif, String direccion,
			String email,ArrayList<Especialidad>especialidades) {
		super(id, nombre, apellidos, telefono, nif, direccion, email);
		this.especialidades=especialidades;
	}

	public ArrayList<Especialidad> getEspecialidades() {
		return especialidades;
	}

	public void setEspecialidades(ArrayList<Especialidad> especialidades) {
		this.especialidades = especialidades;
	}
	
	//añadir especialidad
	public void añadirespecialidad(Especialidad especialidad) {
		this.especialidades.add(especialidad);
	}

	 @Override
	    public String toString() {
	        return "Cirujano [" + super.toString()
	                + ", especialidades=" + especialidades + "]";
	
	 }
}


