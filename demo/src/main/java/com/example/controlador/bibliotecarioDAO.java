package com.example.controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import com.example.modelo.bibliotecarioVO;

public class bibliotecarioDAO {

    public int insertarBibliotecario(bibliotecarioVO nuevoBibliotecario) {
        nuevoBibliotecario.setIdBibliotecario(0);

        ConectarBase conexion = new ConectarBase();
        String sql = "INSERT INTO bibliotecarios VALUES(?,?,?,?,?,?,?)";

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, nuevoBibliotecario.getIdBibliotecario());
            ps.setString(2, nuevoBibliotecario.getNombre());
            ps.setString(3, nuevoBibliotecario.getApellido());
            ps.setInt(4, nuevoBibliotecario.getDni());
            ps.setString(5, nuevoBibliotecario.getEmail());
            ps.setInt(6, nuevoBibliotecario.getNroEmpleado());
            ps.setString(7, String.valueOf(nuevoBibliotecario.getTurno()));

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                nuevoBibliotecario.setIdBibliotecario(rs.getInt(1));
            }
        } catch (Exception ex) {
            System.out.println("Error al insertar bibliotecario: " + ex.getMessage());
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {}
        }

        return nuevoBibliotecario.getIdBibliotecario();
    }

    public int borrarBibliotecario(bibliotecarioVO bibliotecario) {
        int borradoExitoso = 0;

        ConectarBase conexion = new ConectarBase();
        String sql = "DELETE FROM bibliotecarios WHERE idBibliotecario = ?";

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql);
            ps.setInt(1, bibliotecario.getIdBibliotecario());

            ps.executeUpdate();
            borradoExitoso = 1;
        } catch (Exception ex) {
            System.out.println("Error al borrar bibliotecario: " + ex.getMessage());
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {}
        }

        return borradoExitoso;
    }

    public int actualizarBibliotecario(bibliotecarioVO bibliotecario) {
        int filasActualizadas = 0;

        ConectarBase conexion = new ConectarBase();
        String sql = "UPDATE bibliotecarios SET nombre = ?, apellido = ?, dni = ?, email = ?, nroEmpleado = ?, turno = ? WHERE idBibliotecario = ?";

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql);
            ps.setString(1, bibliotecario.getNombre());
            ps.setString(2, bibliotecario.getApellido());
            ps.setInt(3, bibliotecario.getDni());
            ps.setString(4, bibliotecario.getEmail());
            ps.setInt(5, bibliotecario.getNroEmpleado());
            ps.setString(6, String.valueOf(bibliotecario.getTurno()));
            ps.setInt(7, bibliotecario.getIdBibliotecario());

            ps.executeUpdate();
            filasActualizadas = ps.getUpdateCount();
        } catch (Exception ex) {
            System.out.println("Error al actualizar bibliotecario: " + ex.getMessage());
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {}
        }

        return filasActualizadas;
    }

    public ArrayList<bibliotecarioVO> leerBibliotecarios(String filtros) {
        ArrayList<bibliotecarioVO> listaBibliotecarios = new ArrayList<>();

        ConectarBase conexion = new ConectarBase();
        String sql = "SELECT * FROM bibliotecarios";

        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            if (filtros == null || filtros.isBlank()) {
                sql += " WHERE 1 = 1";
            } else {
                sql += " WHERE " + filtros;
            }

            ps = conexion.conectar().prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                bibliotecarioVO bibliotecario = new bibliotecarioVO();
                bibliotecario.setIdBibliotecario(rs.getInt(1));
                bibliotecario.setNombre(rs.getString(2));
                bibliotecario.setApellido(rs.getString(3));
                bibliotecario.setDni(rs.getInt(4));
                bibliotecario.setEmail(rs.getString(5));
                bibliotecario.setNroEmpleado(rs.getInt(6));
                bibliotecario.setTurno(rs.getString(7).charAt(0));

                listaBibliotecarios.add(bibliotecario);
            }
        } catch (Exception ex) {
            System.out.println("Error al leer bibliotecarios: " + ex.getMessage());
        } finally {
            try {
                ps.close();
                rs.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return listaBibliotecarios;
    }
}