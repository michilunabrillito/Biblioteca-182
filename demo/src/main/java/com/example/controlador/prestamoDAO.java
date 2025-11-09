package com.example.controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Date;
import java.util.ArrayList;

import com.example.modelo.prestamoVO;
import com.example.modelo.alumnoVO;
import com.example.modelo.bibliotecarioVO;
import com.example.modelo.libroVO;

public class prestamoDAO {

    public int insertarPrestamo(prestamoVO nuevoPrestamo) {
        nuevoPrestamo.setIdPrestamo(0);

        ConectarBase conexion = new ConectarBase();
        String sql = "INSERT INTO prestamos VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, nuevoPrestamo.getIdPrestamo());
            ps.setInt(2, nuevoPrestamo.getBibliotecario().getIdBibliotecario());
            ps.setInt(3, nuevoPrestamo.getLibro().getIdLibro());
            ps.setInt(4, nuevoPrestamo.getAlumno().getIdAlumno());
            ps.setDate(5, new java.sql.Date(nuevoPrestamo.getFechaPrestamo().getTime()));
            ps.setDate(6, new java.sql.Date(nuevoPrestamo.getFechaDevolucion().getTime()));

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                nuevoPrestamo.setIdPrestamo(rs.getInt(1));
            }
        } catch (Exception ex) {
            System.out.println("Error al insertar préstamo: " + ex.getMessage());
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {}
        }

        return nuevoPrestamo.getIdPrestamo();
    }

    public int borrarPrestamo(prestamoVO prestamo) {
        int borradoExitoso = 0;

        ConectarBase conexion = new ConectarBase();
        String sql = "DELETE FROM prestamos WHERE idPrestamo = ?";

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql);
            ps.setInt(1, prestamo.getIdPrestamo());

            ps.executeUpdate();
            borradoExitoso = 1;
        } catch (Exception ex) {
            System.out.println("Error al borrar préstamo: " + ex.getMessage());
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {}
        }

        return borradoExitoso;
    }

    public int actualizarPrestamo(prestamoVO prestamo) {
        int filasActualizadas = 0;

        ConectarBase conexion = new ConectarBase();
        String sql = "UPDATE prestamos SET idBibliotecario = ?, idLibro = ?, idAlumno = ?, fechaPrestamo = ?, fechaDevolucion = ? WHERE idPrestamo = ?";

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql);
            ps.setInt(1, prestamo.getBibliotecario().getIdBibliotecario());
            ps.setInt(2, prestamo.getLibro().getIdLibro());
            ps.setInt(3, prestamo.getAlumno().getIdAlumno());
            ps.setDate(4, new Date(prestamo.getFechaPrestamo().getTime()));
            ps.setDate(5, new Date(prestamo.getFechaDevolucion().getTime()));
            ps.setInt(6, prestamo.getIdPrestamo());

            ps.executeUpdate();
            filasActualizadas = ps.getUpdateCount();
        } catch (Exception ex) {
            System.out.println("Error al actualizar préstamo: " + ex.getMessage());
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {}
        }

        return filasActualizadas;
    }

    public ArrayList<prestamoVO> leerPrestamos(String filtros) {
        ArrayList<prestamoVO> listaPrestamos = new ArrayList<>();

        ConectarBase conexion = new ConectarBase();
        String sql = "SELECT * FROM prestamos";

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
                prestamoVO prestamo = new prestamoVO();
                prestamo.setIdPrestamo(rs.getInt(1));

                bibliotecarioVO b = new bibliotecarioVO();
                b.setIdBibliotecario(rs.getInt(2));
                prestamo.setBibliotecario(b);

                libroVO l = new libroVO();
                l.setIdLibro(rs.getInt(3));
                prestamo.setLibro(l);

                alumnoVO a = new alumnoVO();
                a.setIdAlumno(rs.getInt(4));
                prestamo.setAlumno(a);

                prestamo.setFechaPrestamo(rs.getDate(5));
                prestamo.setFechaDevolucion(rs.getDate(6));

                listaPrestamos.add(prestamo);
            }
        } catch (Exception ex) {
            System.out.println("Error al leer préstamos: " + ex.getMessage());
        } finally {
            try {
                ps.close();
                rs.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return listaPrestamos;
    }
}