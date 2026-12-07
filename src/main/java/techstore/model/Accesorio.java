package techstore.model;
import java.math.BigDecimal;
public class Accesorio extends Producto { public Accesorio(int id,String nombre,BigDecimal precio,int stock){super(id,nombre,precio,stock);} public int categoria(){return 3;} public String tipo(){return "Accesorio";} public int garantia(){return 6;} }
