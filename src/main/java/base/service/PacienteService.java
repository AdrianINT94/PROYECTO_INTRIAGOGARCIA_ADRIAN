package base.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import base.model.Paciente;
import base.repository.PacienteRepository;

@Service
public class PacienteService {
	
	@Autowired
	private PacienteRepository pacienteRepository;
	
	public Paciente save(Paciente entity) {
		return pacienteRepository.save(entity);
	}
	
	public Paciente update (Paciente entity) {
		return pacienteRepository.save(entity);
	}
	
	public void delete(Paciente entity) {
		pacienteRepository.delete(entity);
	}
	
	public void delete (Long id) {
		pacienteRepository.deleteById(id);
	}
	
	public Paciente find(Long id) {
		return pacienteRepository.findById(id).orElse(null);
	}
	
	public List<Paciente> findAll(){
		return pacienteRepository.findAll();
	}
	
	public String registrarPaciente(Paciente paciente) {
		if(paciente == null) {
			return "El paciente no puede estar vacio";
		}
		if(paciente.getNombre()== null || paciente.getNombre().isBlank()) {
			return "El nombre es obligatorio";
		}
		if(paciente.getNif()==null || paciente.getNif().isBlank()) {
			return "El NIF/NIE es obligatorio";
		}
		if(paciente.getHistorial() == null) {
			return "El paciente debe tener un historial";
		}
		if(pacienteRepository.findByNif(paciente.getNif()) != null) {
			return "Ya existe un paciente con ese NIF/NIE";
		}
		
		pacienteRepository.save(paciente);
		return "Paciente registrado correctamente";
	}
	
	public String modificarPaciente(Paciente paciente) {
		if(paciente == null) {
			return "El paciente no puede estar vacio";
		}
		if(paciente.getId() == null) {
			return "El id del paciente es obligatorio";
		}
		if(paciente.getNombre() == null || paciente.getNombre().isBlank()) {
			return "El nombre es obligatorio";
		}
		if(paciente.getNif() == null ||paciente.getNif().isBlank()) {
			return "El NIF/NIE es obligatorio";
		}
		
		Paciente existe = pacienteRepository.findByNif(paciente.getNif());
		if(existe != null && !existe.getId().equals(paciente.getId())) {
			return "Ese NIF/NIE  pertenece a otro paciente";
		}
		pacienteRepository.save(paciente);
		return "Paciente modificado perfectamente";
	}
	
	public Paciente buscarPacienteID(Long id) {
		if(id==null) {
			return null;
		}
		return pacienteRepository.findById(id).orElse(null);
	}
	
	
	public ArrayList<Paciente> buscarPacientes(String nombre, String telefono,String email,String nif){
		nombre = (nombre ==null || nombre.isBlank()) ? null : nombre.trim().toLowerCase();
		telefono =(telefono == null || telefono.isBlank()) ? null: telefono.trim().toLowerCase();
		email = (email == null || email.isBlank()) ? null : email.trim().toLowerCase();
		nif = (nif == null || nif.isBlank()) ? null : nif.trim().toLowerCase(); 
	
	ArrayList<Paciente> resultado = new ArrayList<>();
	for(Paciente paciente : pacienteRepository.findAll()) {
		
		if (nombre != null && (paciente.getNombre() == null || !paciente.getNombre().toLowerCase().contains(nombre))) {
			continue;
		}
		if (telefono != null && (paciente.getTelefono() == null || !paciente.getTelefono().toLowerCase().contains(telefono))) {
			continue;
		}
		if (email != null && (paciente.getEmail() == null || !paciente.getEmail().toLowerCase().contains(email))) {
			continue;
		}
		if (nif != null && (paciente.getNif() == null || !paciente.getNif().toLowerCase().contains(nif))) {
			continue;
		}
		resultado.add(paciente);
	}
	return resultado;
	
	}
}
