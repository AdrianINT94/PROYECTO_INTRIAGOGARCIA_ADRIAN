package base;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import base.config.StageManager;
import base.view.FxmlView;
import javafx.application.Application;
import javafx.stage.Stage;


@SpringBootApplication
public class ClinicaDentalApplication extends Application{
	
	protected ConfigurableApplicationContext springContext;
	protected StageManager stageManager;
	
	@Override
	public void init() {
		springContext = springBootApplicationContext();
	}
	
	public static void main(final String[] args) {
		Application.launch(args);
	}
	@Override
	public void start (Stage primaryStage) {
		stageManager = springContext.getBean(StageManager.class,primaryStage);
		displayInitialScene();
	}
	protected void displayInitialScene() {
		stageManager.switchScene(FxmlView.LOGIN);
	}
	private ConfigurableApplicationContext springBootApplicationContext() {
		SpringApplicationBuilder builder = new SpringApplicationBuilder(ClinicaDentalApplication.class);
		String[] args = getParameters().getRaw().stream().toArray(String[]::new);
		return builder.run(args);
	}
	
}
