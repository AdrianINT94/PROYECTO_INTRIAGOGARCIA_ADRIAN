package base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import base.model.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado,Long>{
	
	Empleado findByNif(String nif);

}
