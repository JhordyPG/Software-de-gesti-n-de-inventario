package daoImpl;

import dao.IDaoExtendido;
import dao.IDaoGenerico;
import dataSource.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Usuario;
import org.mindrot.jbcrypt.BCrypt;

public class UsuarioDaoImpl implements IDaoExtendido<Usuario> {

    private Conexion conexion;
    private PreparedStatement ps;
    private ResultSet rs;

    public UsuarioDaoImpl() {
        conexion = Conexion.getInstancia();
    }

    @Override
    public int obtenerId(String nombreUsuario) {
        int id = -1;
        try {
            ps = conexion.conectar().prepareStatement("SELECT IdUsuario FROM Usuario WHERE NombreUsuario = ?");
            ps.setString(1, nombreUsuario);
            rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt("IdUsuario");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al obtener ID de usuario: " + e.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al cerrar recursos: " + ex.getMessage());
            }
            conexion.desconectar();
        }
        return id;
    }

    @Override
    public String obtenerNombre(int idUsuario) {
        String nombre = null;
        try {
            ps = conexion.conectar().prepareStatement("SELECT Nombre FROM Usuario WHERE IdUsuario = ?");
            ps.setInt(1, idUsuario);
            rs = ps.executeQuery();
            if (rs.next()) {
                nombre = rs.getString("Nombre");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al obtener nombre de usuario: " + e.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al cerrar recursos: " + ex.getMessage());
            }
            conexion.desconectar();
        }
        return nombre;
    }

    @Override
    public boolean agregar(Usuario obj) {
        if (existeUsuarioDuplicado(obj)) {
            JOptionPane.showMessageDialog(null, "Error: El usuario ya existe (DNI, nombre de usuario o email duplicado)");
            return false;
        }

        try {
            String hashedPassword = BCrypt.hashpw(obj.getContrasenia(), BCrypt.gensalt());

            ps = conexion.conectar().prepareStatement("INSERT INTO Usuario (Nombre, Apellido, Dni, NombreUsuario, Contrasenia, Email, IdRol) VALUES (?, ?, ?, ?, ?, ?, ?)");
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getApellido());
            ps.setString(3, obj.getDni());
            ps.setString(4, obj.getNombreUsuario());
            ps.setString(5, hashedPassword);
            ps.setString(6, obj.getEmail());
            ps.setInt(7, obj.getIdRol());

            if (ps.executeUpdate() > 0) {
                ps.close();
                return true;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        } finally {
            ps = null;
            conexion.desconectar();
        }

        return false;
    }

    @Override
    public boolean actualizar(Usuario obj) {

        try {
            ps = conexion.conectar().prepareStatement("UPDATE Usuario SET Nombre=?,Apellido= ?,Dni=?,NombreUsuario=?,Contrasenia=?,Email=?,IdRol=? WHERE IdUsuario=?");
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getApellido());
            ps.setString(3, obj.getDni());
            ps.setString(4, obj.getNombreUsuario());
            ps.setString(5, obj.getContrasenia());
            ps.setString(6, obj.getEmail());
            ps.setInt(7, obj.getIdRol());
            ps.setInt(8, obj.getIdUsuario());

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
    public boolean eliminar(Usuario obj) {
        try {
            ps = conexion.conectar().prepareStatement("DELETE FROM Usuario WHERE IdUsuario=?");
            ps.setInt(1, obj.getIdUsuario());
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
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();
        try {
            ps = conexion.conectar().prepareStatement("select * from Usuario");
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Usuario(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getInt(8)));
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
    public List<Usuario> listar(Usuario obj) {
        List<Usuario> lista = new ArrayList<>();

        boolean encontrado = false;

        try {
            if (obj.getIdUsuario() != 0) {
                ps = conexion.conectar().prepareStatement("select * from Usuario where idUsuario=?");
                ps.setInt(1, obj.getIdUsuario());
            } else {
                ps = conexion.conectar().prepareStatement("select * from Usuario where Nombre like ?");
                ps.setString(1, "%" + obj.getNombreUsuario() + "%");
            }

            obj = null;

            rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Usuario(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getInt(8)));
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

    public Usuario obtenerUsuario(String nombreUsuario, String contrasenia) {
        Usuario usuario = null;

        try {
            ps = conexion.conectar().prepareStatement("SELECT * FROM Usuario WHERE NombreUsuario=?");
            ps.setString(1, nombreUsuario);

            rs = ps.executeQuery();

            if (rs.next()) {
                String hashed = rs.getString("Contrasenia");

                // Validar la contraseña ingresada con el hash
                if (BCrypt.checkpw(contrasenia, hashed)) {
                    usuario = new Usuario(
                            rs.getInt("IdUsuario"),
                            rs.getString("Nombre"),
                            rs.getString("Apellido"),
                            rs.getString("Dni"),
                            rs.getString("NombreUsuario"),
                            rs.getString("Contrasenia"),
                            rs.getString("Email"),
                            rs.getInt("IdRol")
                    );
                } // Si no coincide, usuario se queda null
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            usuario = null;
        } finally {
            ps = null;
            rs = null;
            conexion.desconectar();
        }

        return usuario;
    }

    private boolean existeUsuarioDuplicado(Usuario obj) {
        try {
            ps = conexion.conectar().prepareStatement(
                    "SELECT COUNT(*) FROM Usuario WHERE Dni = ? OR NombreUsuario = ? OR Email = ?"
            );
            ps.setString(1, obj.getDni());
            ps.setString(2, obj.getNombreUsuario());
            ps.setString(3, obj.getEmail());

            rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return true;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        } finally {
            ps = null;
            rs = null;
            conexion.desconectar();
        }

        return false;
    }

}
