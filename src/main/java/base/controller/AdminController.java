package base.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;
import base.view.FxmlView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

@Controller
public class AdminController {
	
	
	@Lazy
	@Autowired
	private StageManager stageManager;

	@FXML
	private void  logout(ActionEvent event ) {
		stageManager.switchScene(FxmlView.LOGIN);
		
	}
		
	@FXML
	private void abrirAlergias (ActionEvent event) {
		stageManager.switchScene(FxmlView.ALERGIA);
	
	}
	@FXML
	private void abrirEmpleados(ActionEvent event) {
		stageManager.switchScene(FxmlView.EMPLEADO);
	}

	
	@FXML
	private void abrirPacientes(ActionEvent event) {
		stageManager.switchScene(FxmlView.PACIENTE);
	}
}
	/*
	@FXML
	private void abrirConfiguracion(ActionEvent event){
		stageManager.switchScene(FxmlView.);
	}
}
*/
