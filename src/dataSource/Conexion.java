package dataSource;

import java.sql.*;
import javax.swing.JOptionPane;

public class Conexion {

   
    private final String URL = "jdbc:mysql://localhost:3306/bd_gestioninventario?useSSL=false&serverTimezone=UTC";
    private final String USER = "root";
    private final String PASSWORD = ""; // Deja en blanco si no has configurado contraseña en XAMPP
    public static Conexion instancia;
    public Connection conexion;

    private Conexion() {}

    public Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            return conexion;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la conexión: " + e.getMessage());
            return null;
        }
    }

    public void desconectar() {
        try {
            if (this.conexion != null && !this.conexion.isClosed()) {
                this.conexion.close();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public synchronized static Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }
}
