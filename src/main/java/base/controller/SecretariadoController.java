package base.controller;

import java.net.URL;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;
import base.view.FxmlView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;


@Controller
public class SecretariadoController implements Initializable{
	
	@Lazy
	@Autowired
	private StageManager stageManager;
	
	
	@FXML
	private Button btnpacientes;
	
	@FXML
	private void abrirPacientes(ActionEvent event) {
		stageManager.switchScene(FxmlView.PACIENTE);
	}
	@FXML
	private void abrirCitas(ActionEvent event) {
		stageManager.switchScene(FxmlView.CITA);
	}
	
	@FXML
	private void abrirHistorial(ActionEvent event) {
		stageManager.switchScene(FxmlView.HISTORIAL);
	}
	
	
	@FXML
	private void logout (ActionEvent event) {
			stageManager.switchScene(FxmlView.LOGIN);
		}
	
	@Override
	public void initialize(URL location,ResourceBundle resources) {
			
		
	}
}
