package techstore.controller;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.beans.property.SimpleStringProperty;
import techstore.model.Registro;
import techstore.repository.ComercialRepository;
import techstore.dao.MySqlComercialDAO;
public class HistorialController {
 @FXML private TableView<Registro> tabla;
 @FXML private TableColumn<Registro,String> fecha,producto,accion,detalle;
 @FXML private TextField buscar;
 @FXML private Label mensaje;
 private final ComercialRepository repo=new ComercialRepository(new MySqlComercialDAO());
 private final ObservableList<Registro> datos=FXCollections.observableArrayList();
 @FXML public void initialize(){fecha.setCellValueFactory(c->new SimpleStringProperty(c.getValue().fecha()));producto.setCellValueFactory(c->new SimpleStringProperty(c.getValue().producto()));accion.setCellValueFactory(c->new SimpleStringProperty(c.getValue().accion()));detalle.setCellValueFactory(c->new SimpleStringProperty(c.getValue().detalle()));var filtro=new FilteredList<>(datos,r->true);tabla.setItems(filtro);buscar.textProperty().addListener((o,a,b)->filtro.setPredicate(r->(r.producto()+" "+r.accion()+" "+r.fecha()).toLowerCase().contains(b.toLowerCase())));}
 public void cargar(boolean ventas){try{datos.setAll(repo.historial(ventas));mensaje.setText("Registros: "+datos.size());}catch(java.sql.SQLException e){mensaje.setText(e.getMessage());}}
}
