package base.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;
import base.view.FxmlView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

@Controller
public class PerfilController {

		@Lazy
		@Autowired
		private StageManager stageManager;
		
		@FXML
		private Label lblId;
		@FXML
		private Label lblNombre;
		@FXML
		private Label lblNif;
		@FXML
		private Label lblTelefono;
		@FXML
		private Label lblEmail;
		@FXML
		private Label lblDireccion;
		
		@FXML
		private ListView<String> listaEspecialidades;
		
		
		public void initialize() {
			cargarFichaCirujano();
		}
		private void cargarFichaCirujano() {
			
		}
		@FXML
		private void volver(ActionEvent event) {
			stageManager.switchScene(FxmlView.CIRUJANO);
		}
}
