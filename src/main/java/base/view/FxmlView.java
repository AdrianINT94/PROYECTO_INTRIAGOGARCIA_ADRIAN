package base.view;

import java.util.ResourceBundle;

public enum FxmlView {
	
	LOGIN{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("login.title");
			
		}
		
		@Override
		public String getFxmlFile() {
			return "/fxml/Login.fxml";
		}
	},
	ADMIN{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("admin.title");
		}
		
		@Override
		public String getFxmlFile() {
			return "/fxml/Admin.fxml";
		}
	},
	SECRETARIADO{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("secretariado.title");
		}
		
		@Override
		public String getFxmlFile() {
			return "/fxml/Secretariado.fxml";
		}
		
	},
	ENFERMERIA{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("enfermeria.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Enfermeria.fxml";
		}
	},
	CIRUJANO{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("cirujano.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Cirujano.fxml";
		}
	},
	INVITADO{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("invitado.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Invitado.fxml";
		}
	},
	ALERGIA{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("alergia.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Alergia.fxml";
		}
	},
	EMPLEADO{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("empleado.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Empleado.fxml";
		}
	},
	PACIENTE{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("paciente.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Paciente.fxml";
		}
	},
	CITA{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("cita.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Cita.fxml";
		}
	},
	HISTORIAL{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("historial.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Historial.fxml";
		}
	},
	INFORME{
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("informe.title");
		}
		@Override
		public String getFxmlFile() {
			return "/fxml/Informe.fxml";
		}
	},
		PERFIL{
			@Override
			public String getTitle() {
				return getStringFromResourceBundle("perfil.title");
			}
			@Override
			public String getFxmlFile() {
				return "/fxml/Perfil.fxml";
			}
		};
	
	
	
	public abstract String getTitle();
	public abstract String getFxmlFile();
	
	String getStringFromResourceBundle(String key) {
		return ResourceBundle.getBundle("Bundle").getString(key);
	}
}
