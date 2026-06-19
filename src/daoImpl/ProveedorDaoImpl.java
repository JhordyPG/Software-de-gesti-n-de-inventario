package daoImpl;

import dao.IDaoExtendido;
import dataSource.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Proveedor;


public class ProveedorDaoImpl implements IDaoExtendido<Proveedor> {

    private Conexion conexion;
    private PreparedStatement ps;
    private ResultSet rs;

    public ProveedorDaoImpl() {
        conexion = Conexion.getInstancia();
    }

    @Override
    public int obtenerId(String texto) {
        int id = -1;
        try {

            ps = conexion.conectar().prepareStatement("select IdProveedor from Proveedor where NombreProveedor=?");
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
            ps = conexion.conectar().prepareStatement("select NombreProveedor from Proveedor where IdProveedor=?");
            ps.setInt(1, id);
            rs = ps.executeQuery();
           if (rs.next()) {
            nombre = rs.getString("NombreProveedor");
        }
        ps.close();
        rs.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al obtener nombre de proveedor: " + e.getMessage());
    }
    return nombre;

    }

@Override
public boolean agregar(Proveedor obj) {
    if (obj.getNombreProveedor().trim().isEmpty() || 
        obj.getDireccion().trim().isEmpty() || 
        obj.getRuc().trim().isEmpty() || 
        obj.getTelefono().trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
        return false;
    }

    if (!obj.getRuc().matches("\\d{11}")) {
        JOptionPane.showMessageDialog(null, "El RUC debe tener exactamente 11 dígitos numéricos");
        return false;
    }

    if (!obj.getTelefono().matches("\\d{7,9}")) {
        JOptionPane.showMessageDialog(null, "El teléfono debe tener entre 7 y 9 dígitos numéricos");
        return false;
    }

    PreparedStatement psCheck = null;
    ResultSet rs = null;

    try {
        String sql = "SELECT * FROM Proveedor WHERE Ruc = ? OR NombreProveedor = ? OR Direccion = ? OR Telefono = ?";
        psCheck = conexion.conectar().prepareStatement(sql);
        psCheck.setString(1, obj.getRuc());
        psCheck.setString(2, obj.getNombreProveedor());
        psCheck.setString(3, obj.getDireccion());
        psCheck.setString(4, obj.getTelefono());

        rs = psCheck.executeQuery();
        if (rs.next()) {
            String mensaje = "No se puede agregar el proveedor. Ya existe uno con: ";
            if (obj.getRuc().equals(rs.getString("Ruc"))) mensaje += "\n- RUC duplicado";
            if (obj.getNombreProveedor().equalsIgnoreCase(rs.getString("NombreProveedor"))) mensaje += "\n- Nombre duplicado";
            if (obj.getDireccion().equalsIgnoreCase(rs.getString("Direccion"))) mensaje += "\n- Dirección duplicada";
            if (obj.getTelefono().equals(rs.getString("Telefono"))) mensaje += "\n- Teléfono duplicado";
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        psCheck.close();
        rs.close();

        ps = conexion.conectar().prepareStatement("INSERT INTO Proveedor (NombreProveedor, Direccion, Ruc, Telefono) VALUES (?, ?, ?, ?)");
        ps.setString(1, obj.getNombreProveedor().trim());
        ps.setString(2, obj.getDireccion().trim());
        ps.setString(3, obj.getRuc().trim());
        ps.setString(4, obj.getTelefono().trim());

        if (ps.executeUpdate() > 0) {
            ps.close();
            return true;
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex.getMessage());
        return false;
    } finally {
        try {
            if (psCheck != null) psCheck.close();
            if (rs != null) rs.close();
        } catch (SQLException e) {
        }
        ps = null;
        conexion.desconectar();
    }

    return false;
}



    @Override
    public boolean actualizar(Proveedor obj) {
        try {
            ps = conexion.conectar().prepareStatement("UPDATE Proveedor SET NombreProveedor=?,Direccion=?,Ruc=?,Telefono=? WHERE IdProveedor=?");
            ps.setString(1, obj.getNombreProveedor());
                ps.setString(2, obj.getDireccion());
            ps.setString(3, obj.getRuc());
            ps.setString(4, obj.getTelefono());
            ps.setInt(5, obj.getIdProveedor());

            if (ps.executeUpdate() > 0) {
                ps.close();
                return true;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return false;
        } finally {
            ps = null;
            conexion.desconectar();
        }

        return false;
    }

    @Override
    public boolean eliminar(Proveedor obj) {

        try {
            ps = conexion.conectar().prepareStatement("DELETE FROM Proveedor WHERE IdProveedor=?");
            ps.setInt(1, obj.getIdProveedor());

            if (ps.executeUpdate() > 0) {
                ps.close();
                return true;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return false;
        } finally {
            ps = null;
            conexion.desconectar();
        }

        return false;
    }

    @Override
    public List<Proveedor> listar() {
        List<Proveedor> lista = new ArrayList<>();

        try {
            ps = conexion.conectar().prepareStatement("select * from proveedor");
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Proveedor(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)));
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
    public List<Proveedor> listar(Proveedor obj) {
        List<Proveedor> lista = new ArrayList<>();
        boolean encontrado = false;

        try {

            if (obj.getIdProveedor()!= 0) {
                ps = conexion.conectar().prepareStatement("select * from Proveedor where IdProveedor=?");
                ps.setInt(1, obj.getIdProveedor());
            } else {
                ps = conexion.conectar().prepareStatement("select * from Proveedor where NombreProveedor like ?");
                ps.setString(1, "%" + obj.getNombreProveedor() + "%");
            }
            obj = null;
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Proveedor(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)));
            }
            ps.close();
            rs.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            lista = null;

        } finally {
            ps = null;
            rs = null;
            conexion.desconectar();
        }

        return lista;
    }
public Proveedor buscarPorNombreORuc(String texto) {
    Proveedor proveedor = null;

    try {
        ps = conexion.conectar().prepareStatement(
            "SELECT * FROM Proveedor WHERE Ruc = ? OR NombreProveedor = ?"
        );
        ps.setString(1, texto);
        ps.setString(2, texto);
        rs = ps.executeQuery();

        if (rs.next()) {
            proveedor = new Proveedor(
                rs.getInt("IdProveedor"),
                rs.getString("NombreProveedor"),
                rs.getString("Direccion"),
                rs.getString("Ruc"),
                rs.getString("Telefono")
            );
        }

        ps.close();
        rs.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al buscar proveedor: " + e.getMessage());
    } finally {
        ps = null;
        rs = null;
        conexion.desconectar();
    }

    return proveedor;
}
}//end ProveedorDaoImpl