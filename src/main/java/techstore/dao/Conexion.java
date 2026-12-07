package techstore.dao;
import java.sql.*;
public class Conexion { public static Connection abrir() throws SQLException {return DriverManager.getConnection(System.getProperty("db.url","jdbc:mysql://localhost:3307/techstore360"),System.getProperty("db.user","root"),System.getProperty("db.password",""));} }
