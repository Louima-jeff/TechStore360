package techstore;
import javafx.application.Application; import javafx.fxml.FXMLLoader; import javafx.scene.Scene; import javafx.stage.Stage;
public class App extends Application {public void start(Stage stage)throws Exception{stage.setTitle("TechStore360 | Inventario");stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/inventario.fxml")),900,550));stage.show();} public static void main(String[] args){launch(args);} }
