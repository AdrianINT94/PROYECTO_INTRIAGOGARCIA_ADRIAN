package base.controller;

import java.net.URL;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import base.config.StageManager;

import base.service.AutenticacionService;
import base.model.Perfil;
import base.model.Sesion;
import base.view.FxmlView;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

@Controller
public class LoginController implements Initializable{
	
	@FXML
	private TextField txtUsuario;
	
	@FXML
	private PasswordField txtPassword;
	
	@FXML
	private Label lblError;
	
	
	@Autowired
	private AutenticacionService autenticacion;
	
	@Lazy
	@Autowired
	private StageManager stageManager;
	
	@FXML
	private void login(ActionEvent event) {
		String usuario = txtUsuario.getText() != null? txtUsuario.getText().trim() : "";
		String pass = txtPassword.getText() != null ? txtPassword.getText() : "";
	
		if(usuario.isEmpty() || pass.isEmpty()) {
			lblError.setText("Introduce usuario y contrasena");
			return;
		}
		
		if(autenticacion.comprobarAdmin(usuario, pass)) {
			lblError.setText("");
			stageManager.switchScene(FxmlView.ADMIN);
			return;
		}
		
		Sesion sesion = autenticacion.sesionPersonal(usuario, pass);
		if(sesion != null && sesion.isActivo()) {
			lblError.setText("");
			redirigirPorPerfil(sesion.getPerfil());
		}else {
			lblError.setText("Login Failed");
		}

	}
	
	private void redirigirPorPerfil(Perfil perfil) {
		if(perfil == null) {
			lblError.setText("Perfil no valido");
			return;
		}
		switch(perfil) {
		case admin:
			stageManager.switchScene(FxmlView.ADMIN);
			break;
			
		case secretariado:
			stageManager.switchScene(FxmlView.SECRETARIADO);
			break;
			
		case enfermeria:
			stageManager.switchScene(FxmlView.ENFERMERIA);
			break;
			
		case cirujano:
			stageManager.switchScene(FxmlView.CIRUJANO);
			break;	
			
		case invitado:
			stageManager.switchScene(FxmlView.INVITADO);
			break;	
		}
	}
	@Override
	public void initialize(URL location, ResourceBundle resources) {
	}
}

