package techstore.repository;
import techstore.dao.ProductoDAO; import techstore.model.Producto; import java.util.List; import java.sql.SQLException;
public class ProductoRepository {private final ProductoDAO dao; public ProductoRepository(ProductoDAO dao){this.dao=dao;} public List<Producto> listar()throws SQLException{return dao.listar();} public void guardar(Producto p)throws SQLException{dao.guardar(p);} public void actualizar(Producto p)throws SQLException{dao.actualizar(p);} public void eliminar(int id)throws SQLException{dao.eliminar(id);} }
