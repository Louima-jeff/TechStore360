package techstore.model;
import java.math.BigDecimal;
public abstract class Producto {
 private final int id, stock; private final String nombre; private final BigDecimal precio;
 protected Producto(int id,String nombre,BigDecimal precio,int stock){if(nombre==null||nombre.isBlank()||precio==null||precio.signum()<=0||stock<0) throw new IllegalArgumentException("Nombre, precio positivo y stock válido requeridos"); this.id=id;this.nombre=nombre;this.precio=precio;this.stock=stock;}
 public int getId(){return id;} public String getNombre(){return nombre;} public BigDecimal getPrecio(){return precio;} public int getStock(){return stock;}
 public abstract int categoria(); public abstract String tipo(); public abstract int garantia();
 public BigDecimal valorInventario(){return precio.multiply(BigDecimal.valueOf(stock));}
 public static Producto crear(int id,String nombre,BigDecimal precio,int stock,int tipo){return switch(tipo){case 1->new Computador(id,nombre,precio,stock);case 2->new Celular(id,nombre,precio,stock);case 3->new Accesorio(id,nombre,precio,stock);default->throw new IllegalArgumentException("Categoría inválida");};}
 public static Producto crear(String nombre,BigDecimal precio,int stock,int tipo){return crear(0,nombre,precio,stock,tipo);}
}
