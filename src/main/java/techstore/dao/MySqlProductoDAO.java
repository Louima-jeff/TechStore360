package techstore.dao;
import java.sql.*; import java.util.*; import techstore.model.Producto;
public class MySqlProductoDAO implements ProductoDAO {
 public List<Producto> listar() throws SQLException {List<Producto> lista=new ArrayList<>();try(var c=Conexion.abrir();var s=c.prepareStatement("SELECT id,nombre,precio,stock,categoria_id FROM producto ORDER BY id");var r=s.executeQuery()){while(r.next())lista.add(Producto.crear(r.getInt(1),r.getString(2),r.getBigDecimal(3),r.getInt(4),r.getInt(5)));}return lista;}
 private void escribir(Producto p,boolean actualizar) throws SQLException {String sql=actualizar?"UPDATE producto SET nombre=?,precio=?,stock=?,categoria_id=? WHERE id=?":"INSERT INTO producto(nombre,precio,stock,categoria_id) VALUES(?,?,?,?)";try(var c=Conexion.abrir();var s=c.prepareStatement(sql)){s.setString(1,p.getNombre());s.setBigDecimal(2,p.getPrecio());s.setInt(3,p.getStock());s.setInt(4,p.categoria());if(actualizar)s.setInt(5,p.getId());s.executeUpdate();}}
 public void guardar(Producto p)throws SQLException{escribir(p,false);} public void actualizar(Producto p)throws SQLException{escribir(p,true);} public void eliminar(int id)throws SQLException{try(var c=Conexion.abrir();var s=c.prepareStatement("DELETE FROM producto WHERE id=?")){s.setInt(1,id);s.executeUpdate();}}
}
