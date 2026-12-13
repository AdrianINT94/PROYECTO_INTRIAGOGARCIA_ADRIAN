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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "PACIENTES")
public class Paciente {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	@Column(name= "id_paciente")
	private Long id;
	@Column(name ="nombre" , nullable = false,length=100)
	private String nombre;
	@Column(name="telefono",length = 20)
	private String telefono;
	@Column(name = "fecha_nacimiento")
	private LocalDate fechanacimiento;
	@Column(name="direccion",length=200)
	private String direccion;
	@Column(name ="nif",length=15,unique=true)
	private String nif;
	@Column(name = "email",length =100)
	private String email;
	@OneToOne(mappedBy ="paciente",cascade =CascadeType.ALL)
	private Historial historial;
	@OneToMany(mappedBy ="paciente",cascade = CascadeType.ALL,fetch=FetchType.LAZY)
	
	private ArrayList <Tratamiento> tratamientos= new ArrayList<Tratamiento>(); 
	
	public Paciente() {
	}

	public Paciente(Long id, String nombre, String telefono, LocalDate fechanacimiento, String direccion, String nif,
			String email) {
		this.id = id;
		this.nombre = nombre;
		this.telefono = telefono;
		this.fechanacimiento = fechanacimiento;
		this.direccion = direccion;
		this.nif = nif;
		this.email = email;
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

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public LocalDate getFechanacimiento() {
		return fechanacimiento;
	}

	public void setFechanacimiento(LocalDate fechanacimiento) {
		this.fechanacimiento = fechanacimiento;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public Historial getHistorial() {
		return historial;
	}

	public void setHistorial(Historial historial) {
		this.historial = historial;
	}

	// añadir tratamiento
	public void añadirTratamiento(Tratamiento tratamiento) {
		tratamientos.add(tratamiento);
	}
	
	
	public ArrayList<Tratamiento> getTratamientos() {
		return tratamientos;
	}

	@Override
	public String toString() {
		return "Paciente [id=" + id + ", nombre=" + nombre + ", telefono=" + telefono + ", fechanacimiento="
				+ fechanacimiento + ", direccion=" + direccion + ", nif=" + nif + ", email=" + email + ", historial=" + historial
	            + ", tratamientos=" + tratamientos + "]";
	}
	
	

}
