package base.service;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import base.model.Alergia;
import base.model.Medicamento;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

@Service
public class ServiceGestionalergia {

	public List<Alergia> leerAlergias() {
		File carpeta = new File ("src/main/resources/Alergia/");
		File[] archivos = carpeta.listFiles();
		
		
		ArrayList<Alergia> listaAlergias = new ArrayList<Alergia>();
		if(archivos == null) {
			System.out.println("No se encuentra la carpeta Alergia");
			return listaAlergias;
		}

		for(File archivo :archivos) {
			if(!archivo.isFile() || !archivo.getName().endsWith(".dat")) {
				continue;
			}
			try {
				FileInputStream fichero = new FileInputStream (archivo);
				ObjectInputStream entrada = new ObjectInputStream(fichero);
				
				Alergia alergia = (Alergia) entrada.readObject();
				listaAlergias.add(alergia);
				entrada.close();
				
			}catch(Exception e) {
				System.out.println("Error al leer");
			}
			
		}
	//ordena la lista y las compara por ID
		Collections.sort(listaAlergias,new Comparator<Alergia>() {
		@Override
		public int compare(Alergia a1,Alergia a2) {
			return a1.getId().compareTo(a2.getId());
		}
		
});
		return listaAlergias;
		
	}
	//creacion de la alergia  junto con el medicamento
		public void CrearAlergia(String nombreAlergia,String nombremedicamento,String principio,int dosis) {
			
			File carpeta = new File("src/main/resources/Alergia");
			File[] archivos = carpeta.listFiles();
			long id =1;
			
			if(archivos !=null) {
				for(File archivo:archivos) {
					if(archivo.getName().endsWith(".dat")) {
						id++;
					}
				}
			}
			
			
			if(nombreAlergia.isBlank() || nombremedicamento.isBlank()|| principio.isBlank() ||dosis<=0) {
				System.out.println("Los datos no son validos");
				return;
			}
			
			
			Medicamento medicamento = new Medicamento(id,nombremedicamento,principio,dosis);
			Alergia alergia = new Alergia(id,nombreAlergia,medicamento);
		
			try {
				File archivo = new File(carpeta,id + ".dat");
				FileOutputStream fichero = new FileOutputStream(archivo);
				ObjectOutputStream Salida = new ObjectOutputStream(fichero);
				
				Salida.writeObject(alergia);
				Salida.close();
				System.out.println("Alergia guardada correctamente");
				
			}catch(Exception e) {
				System.out.println("Error al guardar la alergia");
			}
		
		}
		
		public void editarAlergia(long id, String nombre,String  nombremedicamento,String principio,int dosis) {

			try {
				
				File carpeta = new File("src/main/resources/Alergia");
				File archivo = new File(carpeta,id + ".dat");
				
				
				FileInputStream fichero = new FileInputStream(archivo);
				ObjectInputStream entrada = new ObjectInputStream(fichero);
				
				Alergia alergia =(Alergia) entrada.readObject();
				entrada.close();
				//validaciones
				
				if(nombre.isBlank()  || nombremedicamento.isBlank() || principio.isBlank() || dosis <=0) {
					System.out.println("Los datos no son validos");
					return;
				}
	
				alergia.setNombre(nombre);
				Medicamento medicamento = alergia.getMedicamento();
				medicamento.setNombre(nombremedicamento);
				medicamento.setPrincipio(principio);
				medicamento.setDosis(dosis);
				
				FileOutputStream  ficheroSalida = new FileOutputStream(archivo);
				ObjectOutputStream salida = new ObjectOutputStream(ficheroSalida);
				salida.writeObject(alergia);
				
				salida.close();
				System.out.println("Alergia editada bien");
				
			}catch(Exception e) {
				System.out.println("Error al editar las alergias" + e.getMessage());
			}
		}
		
	}
