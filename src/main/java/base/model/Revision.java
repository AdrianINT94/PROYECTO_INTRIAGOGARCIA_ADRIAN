package base.model;

import java.time.LocalDateTime;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("REVISION")
public class Revision extends Cita{
	
	
	
	public Revision() {
		super();
	}

	public Revision(Long id, LocalDateTime fechaHora,String anotacion) {
		super(id, fechaHora,anotacion);
		
	}

	@Override
	public String toString() {
		return "Revisiones ["  + super.toString() + "]";
	}

	
	
	}
	


