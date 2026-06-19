package daoImpl;

import dao.IDaoExtendido;
import dataSource.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Categoria;


public class CategoriaDaoImpl implements IDaoExtendido<Categoria>{

    private Conexion conexion;
    private PreparedStatement ps;
    private ResultSet rs;

    public CategoriaDaoImpl() {
        conexion = Conexion.getInstancia();
    }

    @Override
    public int obtenerId(String texto) {
        int id = -1;

        try {
            ps = conexion.conectar().prepareStatement("select IdCategoria from Categoria where NombreCategoria=?");
            ps.setString(1, texto);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                id = rs.getInt(1);
            }

            ps.close();
            rs.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            ps = null;
            rs = null;
            conexion.desconectar();
        }
        return id;
    }

   
    @Override
    public String obtenerNombre(int id) {
    String nombre = null;

    try {
        ps = conexion.conectar().prepareStatement("SELECT NombreCategoria FROM Categoria WHERE IdCategoria = ?");
        ps.setInt(1, id);
        rs = ps.executeQuery();

        if (rs.next()) {
            nombre = rs.getString("NombreCategoria"); // Usar nombre de columna
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al obtener nombre de categoría: " + e.getMessage());
    } finally {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cerrar recursos: " + ex.getMessage());
        }
        conexion.desconectar();
    }

    return nombre;
}


    @Override
    public boolean agregar(Categoria obj) {
        return false;
    }

    @Override
    public boolean actualizar(Categoria obj) {
        return false;
    }

    @Override
    public boolean eliminar(Categoria obj) {
        return false;
    }
    
    @Override
    public List<Categoria> listar() {
        List<Categoria> lista = new ArrayList<>();
        try {
            ps = conexion.conectar().prepareStatement("select * from Categoria");
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Categoria(rs.getInt(1), rs.getString(2), rs.getString(3)));
            }
            ps.close();
            rs.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            ps = null;
            rs = null;
            conexion.desconectar();
        }
        return lista;
    }

    @Override
    public List<Categoria> listar(Categoria obj) {
        return null;
    }
}//end CategoriaDaoImpl
