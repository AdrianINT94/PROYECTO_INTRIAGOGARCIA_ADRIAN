package base.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import base.model.Cirujano;
import base.model.Empleado;
import base.model.Enfermeria;
import base.model.Perfil;
import base.model.Secretario;
import base.repository.EmpleadoRepository;

@Service
public class EmpleadoService {

	@Autowired
	private EmpleadoRepository empleadoRepository;
	
	public Empleado save(Empleado entity) {
		return empleadoRepository.save(entity);
		
	}
	public Empleado update(Empleado entity) {
		return empleadoRepository.save(entity);
	}
	public void delete(Empleado entity) {
		empleadoRepository.delete(entity);
	}
	
	public void delete(Long id) {
		empleadoRepository.deleteById(id);
	}
	public Empleado find(Long id) {
		return empleadoRepository.findById(id).orElse(null);
	}
	
	public List<Empleado> findAll(){
		return empleadoRepository.findAll();
	}
	
	public String registrarEmpleado(Empleado empleado,String username, String password,Perfil perfil) {
		if(empleado == null || perfil == null) {
			return "Los datos del empleado o el perfil no son validos";
		}
		
		String nif = empleado.getNif() == null? "":empleado.getNif().trim();
		String user = username == null ? "":username.trim();
		String pass = password == null ? "":password.trim();
		
		if(user.contains(" ") || pass.contains(" ")) {
			return "El usuario y la contraseña no pueden tener espacios";
		}
		if(nif.isEmpty() || user.isEmpty() || pass.isEmpty()) {
			return "NIF usuario y la contraseña son obligatorios";
		}
		if(empleadoRepository.findByNif(nif) != null) {
			return "Ese NIF/NIE ya existe";
		}
		if(!datosEspecificos(empleado,perfil)) {
			return "Datos del puesto no validos";
		}
		
		empleado.setNif(nif);
		empleadoRepository.save(empleado);
		return "Empleado registrado correctamente";
		
	}
	
	private boolean datosEspecificos(Empleado empleado,Perfil perfil) {
		return switch(perfil) {
		
		case secretariado -> empleado instanceof Secretario secretario && secretario.getAniosExperiencia() >= 0;
		case enfermeria -> empleado instanceof Enfermeria enfermeria && (enfermeria.getCategoria() == 'A' || enfermeria.getCategoria() == 'B' || enfermeria.getCategoria() == 'C');
		case cirujano -> empleado instanceof Cirujano;
		
		default -> false;
		};
		
		}

	}
	
	
	

