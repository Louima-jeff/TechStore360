package techstore.dao;
import techstore.model.Producto; import java.util.List; import java.sql.SQLException;
public interface ProductoDAO { List<Producto> listar() throws SQLException; void guardar(Producto p) throws SQLException; void actualizar(Producto p) throws SQLException; void eliminar(int id) throws SQLException; }
