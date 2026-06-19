package daoImpl;

import dao.IDaoGenerico;
import dataSource.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Inventario;

public class InventarioDaoImpl implements IDaoGenerico<Inventario> {

    private Conexion conexion;
    private PreparedStatement ps;
    private ResultSet rs;

    public InventarioDaoImpl() {
        conexion = Conexion.getInstancia();
    }

    @Override
    public boolean agregar(Inventario obj) {
        return false;
    }

    @Override
    public boolean actualizar(Inventario obj) {
        return false;
    }

    @Override
    public boolean eliminar(Inventario obj) {
        return false;
    }

    @Override
    public List<Inventario> listar() {
        List<Inventario> lista = new ArrayList<>();
        try {
            ps = conexion.conectar().prepareStatement("SELECT Ivn.IdInventario, Ivn.Entrada, Ivn.Salida, Ivn.Stock,Ism.IdInsumo,Ism.NombreInsumo FROM Inventario Ivn JOIN Insumo Ism ON Ivn.IdInsumo = Ism.IdInsumo");
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Inventario(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getInt(4), rs.getInt(5), rs.getString(6)));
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

    @Override
    public List<Inventario> listar(Inventario obj) {
        List<Inventario> lista = new ArrayList<>();

        try {
            if (obj.getIdInsumo() != 0) {
                ps = conexion.conectar().prepareStatement("SELECT Ivn.IdInventario, Ivn.Entrada, Ivn.Salida, Ivn.Stock,Ism.IdInsumo,Ism.NombreInsumo FROM Inventario Ivn JOIN Insumo Ism ON Ivn.IdInsumo = Ism.IdInsumo where Ism.IdInsumo = ?");
                ps.setInt(1, obj.getIdInsumo());
            } else {
                ps = conexion.conectar().prepareStatement("SELECT Ivn.IdInventario, Ivn.Entrada, Ivn.Salida, Ivn.Stock,Ism.IdInsumo,Ism.NombreInsumo FROM Inventario Ivn JOIN Insumo Ism ON Ivn.IdInsumo = Ism.IdInsumo WHERE Ism.NombreInsumo LIKE ?");
                ps.setString(1, "%" + obj.getNombreInsumo() + "%");
            }

            obj = null;
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Inventario(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getInt(4), rs.getInt(5), rs.getString(6)));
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

    public boolean actualizarInventario(int idInsumo, int cantidadEntrada, int cantidadSalida) {
        try {
            Connection conn = conexion.conectar();

            ps = conn.prepareStatement("SELECT IdInventario, Entrada, Salida, Stock FROM Inventario WHERE IdInsumo = ?");
            ps.setInt(1, idInsumo);
            rs = ps.executeQuery();

            if (rs.next()) {

                int idInventario = rs.getInt("IdInventario");
                int entradaActual = rs.getInt("Entrada");
                int salidaActual = rs.getInt("Salida");

                int nuevaEntrada = entradaActual + cantidadEntrada;
                int nuevaSalida = salidaActual + cantidadSalida;

                rs.close();
                ps.close();

                ps = conn.prepareStatement("UPDATE Inventario SET Entrada = ?, Salida = ? WHERE IdInventario = ?");
                ps.setInt(1, nuevaEntrada);
                ps.setInt(2, nuevaSalida);
                ps.setInt(3, idInventario);

                int filas = ps.executeUpdate();
                ps.close();
                return filas > 0;

            } else {

                rs.close();
                ps.close();

                ps = conn.prepareStatement("INSERT INTO Inventario (Entrada, Salida, IdInsumo) VALUES (?, ?, ?)");
                ps.setInt(1, cantidadEntrada);
                ps.setInt(2, cantidadSalida);
                ps.setInt(3, idInsumo);

                int filas = ps.executeUpdate();
                ps.close();
                return filas > 0;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar inventario: " + e.getMessage());
            return false;
        } finally {
            ps = null;
            rs = null;
            conexion.desconectar();
        }
    }

    public int obtenerStockPorIdInsumo(int idInsumo) {
        int stock = 0;

        try {
            ps = conexion.conectar().prepareStatement("SELECT Stock FROM inventario WHERE IdInsumo = ?");
            ps.setInt(1, idInsumo);
            rs = ps.executeQuery();

            if (rs.next()) {
                stock = rs.getInt("Stock");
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

        return stock;
    }
}
