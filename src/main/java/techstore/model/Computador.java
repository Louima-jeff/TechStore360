package techstore.model;
import java.math.BigDecimal;
public class Computador extends Producto { public Computador(int id,String nombre,BigDecimal precio,int stock){super(id,nombre,precio,stock);} public int categoria(){return 1;} public String tipo(){return "Computador";} public int garantia(){return 24;} }
