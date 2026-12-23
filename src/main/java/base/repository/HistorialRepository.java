package base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import base.model.Historial;

@Repository
public interface HistorialRepository extends JpaRepository<Historial,Long>{
	

}
