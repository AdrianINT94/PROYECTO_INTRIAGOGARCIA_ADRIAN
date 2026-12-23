package base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import base.model.Cita;

@Repository
public interface CitaRepository extends JpaRepository<Cita,Long> {

}
