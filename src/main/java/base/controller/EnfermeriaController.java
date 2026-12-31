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

@Controller
public class EnfermeriaController implements Initializable{

	@Lazy
	@Autowired
	private StageManager stageManager;
	
	@FXML
	private void logout (ActionEvent event) {
		stageManager.switchScene(FxmlView.LOGIN);
	}
	@FXML
	private void abrirAlergias(ActionEvent event) {
		stageManager.switchScene(FxmlView.ALERGIA);
	}
	@FXML
	private void abrirPacientes(ActionEvent event) {
		stageManager.switchScene(FxmlView.PACIENTE);
	}
	@FXML
	private void abrirInformes(ActionEvent event) {
		stageManager.switchScene(FxmlView.INFORME);
	}
	
	@Override
	public void initialize(URL location,ResourceBundle resources) {
}
}
