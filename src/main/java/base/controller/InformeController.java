package base.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;
import base.view.FxmlView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

@Controller
public class InformeController {

		@Lazy
		@Autowired
		private StageManager stageManager;
		
		@FXML
		private void volver(ActionEvent event) {
			stageManager.switchScene(FxmlView.CIRUJANO);
		}
}
