package base.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;
import base.model.Alergia;
import base.service.ServiceGestionalergia;
import base.view.FxmlView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


@Controller
public class AlergiaController  implements Initializable{

		@FXML
		private TextField txtNombreAlergia;
		
		@FXML
		private TextField txtMedicamento;
		@FXML
		private TextField txtPrincipio;
		@FXML
		private TextField txtDosis;
		@FXML
		private TextField txtIdEditar;
		@FXML
		private Label lblEstado;
		@Autowired
		private ServiceGestionalergia serviceGestionalergia;
		
		
		@Lazy
		@Autowired
		private StageManager stageManager;
		
		@FXML
		private void listarAlergias(ActionEvent event) {
			List<Alergia> alergias = serviceGestionalergia.leerAlergias();
			lblEstado.setText("Total alergias: " + alergias.size()) ;
		}
		@FXML
		private void crearAlergia(ActionEvent event) {
			String nombreAlergia = txtNombreAlergia.getText() != null? txtNombreAlergia.getText().trim() :"";
			String medicamento = txtMedicamento.getText() != null ?txtMedicamento.getText().trim() :"";
			String principio = txtPrincipio.getText() != null ? txtPrincipio.getText().trim() : "";
			String dosistexto = txtDosis.getText() != null ? txtDosis.getText().trim() :"";
		
		if(nombreAlergia.isEmpty() || medicamento.isEmpty() || principio.isEmpty() || dosistexto.isEmpty()) {
			lblEstado.setText("Completa todos los campos");
			return;
			
		}
		try {
			int dosis = Integer.parseInt(dosistexto);
			serviceGestionalergia.CrearAlergia(nombreAlergia, medicamento, principio, dosis);
			lblEstado.setText("Alergia guardada");
		
		}catch(NumberFormatException e) {
			lblEstado.setText("La dosis debe ser un numero");
		}
		}
		
		@FXML
		private void editarAlergia(ActionEvent event) {
			String idTexto =txtIdEditar.getText() != null ? txtIdEditar.getText().trim(): "";
			String nombreAlergia = txtNombreAlergia.getText() != null? txtNombreAlergia.getText().trim() : "";
			String medicamento = txtMedicamento.getText() != null ? txtMedicamento.getText().trim(): "" ;
			String principio = txtPrincipio.getText() != null ?  txtPrincipio.getText().trim():"";
			String dosistexto = txtDosis.getText() != null ? txtDosis.getText().trim():" ";
			
			
			if(idTexto.isEmpty() || nombreAlergia.isEmpty() || medicamento.isEmpty() || principio.isEmpty() || dosistexto.isEmpty()) {
				lblEstado.setText("Completa todos los campos");
				return;
			}
			try {
				long id =Long.parseLong(idTexto);
				int dosis = Integer.parseInt(dosistexto);
				serviceGestionalergia.editarAlergia(id, nombreAlergia, medicamento, principio, dosis);
				lblEstado.setText("Alergia actualizada");
				
			}catch(NumberFormatException e) {
				lblEstado.setText("ID o dosis no validos");
			}
		}
		
		@FXML
		private void volver(ActionEvent event) {
			stageManager.switchScene(FxmlView.ENFERMERIA);
		}
		@Override
		public void initialize(URL location,ResourceBundle resources) {
			
		}
		
		
		
		}

