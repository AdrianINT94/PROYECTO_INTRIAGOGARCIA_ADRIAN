package base.config;

import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

@Component
public class SpringFXMLLoader {
	
	private final ResourceBundle resourceBundle;
	private final ApplicationContext context;
	
	@Autowired
	public SpringFXMLLoader (ApplicationContext context,ResourceBundle resourceBundle) {
		this.resourceBundle = resourceBundle;
		this.context = context;
	}
	
	public Parent load(String fxmlPath) {
		try {
			FXMLLoader loader = new FXMLLoader();
			loader.setControllerFactory(context::getBean);
			loader.setResources(resourceBundle);
			loader.setLocation(getClass().getResource(fxmlPath));
			return loader.load();
		}catch(Exception e) {
			System.err.println("Error al cargar el FXML " + fxmlPath + " - " +e.getMessage());
			return null;
		}
	}
}
