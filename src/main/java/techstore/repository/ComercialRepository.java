package techstore.repository;
import techstore.dao.ComercialDAO;
import techstore.model.Registro;
import java.util.List;
import java.sql.SQLException;
public class ComercialRepository {
 private final ComercialDAO dao;
 public ComercialRepository(ComercialDAO dao){this.dao=dao;}
 public void vender(int id,int cantidad)throws SQLException{dao.vender(id,cantidad);}
 public List<Registro> historial(boolean ventas)throws SQLException{return dao.historial(ventas);}
}
