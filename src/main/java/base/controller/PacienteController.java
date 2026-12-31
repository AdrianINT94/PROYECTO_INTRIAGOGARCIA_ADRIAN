package base.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;
import base.view.FxmlView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

@Controller
public class PacienteController {

		@Lazy
		@Autowired
		private StageManager stageManager;
		
		@FXML
		private void volverAdmin(ActionEvent event) {
			stageManager.switchScene(FxmlView.ADMIN);
		}
}
