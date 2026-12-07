package techstore.dao;
import java.sql.SQLException;
import java.util.List;
import techstore.model.Registro;
public interface ComercialDAO {
 void vender(int id,int cantidad) throws SQLException;
 List<Registro> historial(boolean ventas) throws SQLException;
}
