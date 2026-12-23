package base.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import base.model.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente,Long>{
	
	Paciente findByNif(String nif);
}
