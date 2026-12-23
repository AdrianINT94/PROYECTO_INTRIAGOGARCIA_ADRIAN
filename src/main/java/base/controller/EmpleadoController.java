package base.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;
import base.model.Empleado;
import base.service.EmpleadoService;
import base.view.FxmlView;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

@Controller
public class EmpleadoController {

	
	private void cargarEmpleados() {
		tablaEmpleados.setItems(FXCollections.observableArrayList(empleadoService.findAll()));
	}

		@Autowired
		private EmpleadoService empleadoService;
		
		@Lazy
		@Autowired
		private StageManager stageManager;
		
		@FXML
		private void volverAdmin(ActionEvent event) {
			stageManager.switchScene(FxmlView.ADMIN);
		}
		

		@FXML
		private TableView<Empleado> tablaEmpleados;
		@FXML
		private TableColumn<Empleado, Long> colId;

		@FXML
		private TableColumn<Empleado, String> colNombre;

		@FXML
		private TableColumn<Empleado, String> colApellidos;

		@FXML
		private TableColumn<Empleado, String> colNif;

		@FXML
		private TableColumn<Empleado, String> colTelefono;
		
		@FXML
		private TableColumn<Empleado, String> colEmail;

		
		@FXML
		private void initialize() {
			colId.setCellValueFactory(new PropertyValueFactory<> ("id"));
			colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
			colApellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
			colNif.setCellValueFactory(new PropertyValueFactory<>("nif"));
			colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
			colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
		
			cargarEmpleados();
		}
		
}
