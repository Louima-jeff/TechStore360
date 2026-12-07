package techstore.dao;
import java.sql.*;
import java.util.*;
import java.math.BigDecimal;
import techstore.model.Registro;
public class MySqlComercialDAO implements ComercialDAO {
 public void vender(int id,int cantidad)throws SQLException {
  if(cantidad<=0) throw new IllegalArgumentException("Cantidad positiva requerida");
  try(Connection c=Conexion.abrir()){
   c.setAutoCommit(false);
   try {
    String nombre; BigDecimal precio; int stock;
    try(var s=c.prepareStatement("SELECT nombre,precio,stock FROM producto WHERE id=? FOR UPDATE")){s.setInt(1,id);try(var r=s.executeQuery()){if(!r.next())throw new SQLException("Producto no encontrado");nombre=r.getString(1);precio=r.getBigDecimal(2);stock=r.getInt(3);}}
    if(stock<cantidad)throw new SQLException("Stock insuficiente");
    try(var s=c.prepareStatement("INSERT INTO venta(producto_id,producto_nombre,cantidad,precio_unitario) VALUES(?,?,?,?)")){s.setInt(1,id);s.setString(2,nombre);s.setInt(3,cantidad);s.setBigDecimal(4,precio);s.executeUpdate();}
    try(var s=c.prepareStatement("UPDATE producto SET stock=stock-? WHERE id=?")){s.setInt(1,cantidad);s.setInt(2,id);s.executeUpdate();}
    c.commit();
   }catch(SQLException|RuntimeException e){c.rollback();throw e;}
  }
 }
 public List<Registro> historial(boolean ventas)throws SQLException {
  List<Registro> lista=new ArrayList<>();
  String sql=ventas?"SELECT fecha,producto_nombre,'VENTA',CONCAT(cantidad,' unidades | $',cantidad*precio_unitario) FROM venta ORDER BY id DESC":"SELECT fecha,producto_nombre,accion,CONCAT(COALESCE(stock_anterior,'-'),' -> ',COALESCE(stock_nuevo,'-')) FROM movimiento ORDER BY id DESC";
  try(var c=Conexion.abrir();var s=c.prepareStatement(sql);var r=s.executeQuery()){while(r.next())lista.add(new Registro(r.getString(1),r.getString(2),r.getString(3),r.getString(4)));}return lista;
 }
}
