package techstore.model;
import java.math.BigDecimal;
public class Celular extends Producto { public Celular(int id,String nombre,BigDecimal precio,int stock){super(id,nombre,precio,stock);} public int categoria(){return 2;} public String tipo(){return "Celular";} public int garantia(){return 12;} }
