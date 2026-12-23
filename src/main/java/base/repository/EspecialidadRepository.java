package base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import base.model.Especialidad;

@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad,Long>{
	
	
	
}
