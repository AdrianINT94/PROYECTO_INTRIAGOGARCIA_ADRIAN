package base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import base.model.Tratamiento;

@Repository
public interface TratamientoRepository extends  JpaRepository <Tratamiento,Long>{

}
