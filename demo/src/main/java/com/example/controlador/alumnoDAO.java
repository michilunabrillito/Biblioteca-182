package com.example.controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
//en libro agregar submenu de Borrar libro, Editar libro

import com.example.modelo.alumnoVO;

// Aqui implementamos los métodos CRUD y/o todo lo necesario que relacione libroVO con las operaciones de la base
// CRUD: Create, crear, insertar; Read, leer; Update, actualizar; Delete, borrar
public class alumnoDAO {

    public int insertarAlumno(alumnoVO nuevoAlumno) {

        // Como es un nuevo libro el campo id_libro tiene que ser cero para que el
        // autoincremental de la base le asigne el correspondiente
        nuevoAlumno.setIdAlumno(0);

        ConectarBase conexion = new ConectarBase();

        String sql = "insert into alumno values(?,?,?,?,?,?,?,?)"; // Sentencia SQL para insertar un nuevo libro.

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // Prepara la
            ps.setInt(1, nuevoAlumno.getIdAlumno());
            ps.setString(2, nuevoAlumno.getNombre());
            ps.setString(3, nuevoAlumno.getApellido());
            ps.setInt(4, nuevoAlumno.getDni());
            ps.setString(5, nuevoAlumno.getEmail());
            ps.setInt(6, nuevoAlumno.getNroLegajo());
            ps.setString(7, String.valueOf( nuevoAlumno.getTurno()));
            ps.setString(8, nuevoAlumno.getCarrera());
 

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys(); // Obtiene el ID generado.
            rs.next(); // Baja una fila del resultset: allí está el id asignado en la base de datos.
            nuevoAlumno.setIdAlumno(rs.getInt(1)); // Asigna el ID generado al nuevo libro.
        } catch (Exception ex) {
            System.out.println(ex.getMessage()); // Manejo de excepciones genéricas.
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {
            }
        }
        return nuevoAlumno.getIdAlumno(); // Retorna el ID del nuevo libro o -1 si ocurre un error.
    }

    public int borrarAlumno(alumnoVO alumno) {
       
        int borradoExitoso = 0;

        ConectarBase conexion = new ConectarBase();

        String sql = "delete from alumno where idAlumno = ?"; // Sentencia SQL para insertar un nuevo alumno.

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // Prepara la
            ps.setInt(1, alumno.getIdAlumno());
            
            ps.executeUpdate();
            borradoExitoso = 1;
        } catch (Exception ex) {
            System.out.println(ex.getMessage()); // Manejo de excepciones genéricas.
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {
            }
        }
        return borradoExitoso; // Retorna 0 si falló y 1 si borró exitosamente

        

    }

    public int actualizarAlumno(alumnoVO alumno) {

    // Se procede a actualizar los atributos del id_libro recibido
        
    int filasActualizadas = 0; // False: no se actualizo

    ConectarBase conexion = new ConectarBase();
        //                                   1          2              3         4           5                6                 7
    String sql = "update alumno set nombre = ?, apellido = ?, dni = ?, email = ?, nroLegajo = ?, turno = ?, carrera = ? where idAlumno = ? "; // Sentencia SQL para actualizar los atributos del idLibro

    PreparedStatement ps = null;

    try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // Prepara la
            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getApellido());
            ps.setInt(3, alumno.getDni());
            ps.setString(4, alumno.getEmail());
            ps.setInt(5, alumno.getNroLegajo());
            ps.setInt(6, alumno.getTurno());
            ps.setString(7, alumno.getCarrera());
            ps.setInt(8, alumno.getIdAlumno());
            
            ps.executeUpdate();
            filasActualizadas = ps.getUpdateCount(); 

        } catch (Exception ex) {
            System.out.println(ex.getMessage()); // Manejo de excepciones genéricas.
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {
            }
        }
        return filasActualizadas; // Retorna 0 si ocurre un error o 1 si actualizo OK.
    }
    
    public ArrayList<alumnoVO> leerAlumnos(String filtros){

    ArrayList<alumnoVO> listaAlumnos = new ArrayList<>();

    ConectarBase conexion = new ConectarBase();

    String sql = "select * from alumno "; // Sentencia SQL para leer todos los libros

    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        if (filtros == null || filtros.isBlank()) {
            sql = sql + " where 1 = 1";
        } else  {
            sql = sql + " where " + filtros;
        }

        ps = conexion.conectar().prepareStatement(sql);

        rs = ps.executeQuery();    
        while (rs.next()) {
            alumnoVO alumno = new alumnoVO();
            alumno.setIdAlumno(rs.getInt(1));
            alumno.setNombre(rs.getString(2));
            alumno.setApellido(rs.getString(3));
            alumno.setDni(rs.getInt(4));
            alumno.setEmail(rs.getString(5));
            alumno.setNroLegajo(rs.getInt(6));
            alumno.setTurno(rs.getString(7).charAt(0));
            alumno.setCarrera(rs.getString(8));

            listaAlumnos.add(alumno);
        }

        } catch (Exception ex) {
            System.out.println(ex.getMessage()); // Manejo de excepciones genéricas.
        } finally {
            try {
                ps.close();
                //ps.close();
                //rs.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return listaAlumnos;
    }

    public int eliminarAlumno(int idAlumno){
        int borradoExitoso = 0;
        ConectarBase conexion = new ConectarBase();
        
        String sql = "DELETE FROM alumno WHERE idAlumno = ?";
        PreparedStatement ps = null;
        
        try {
            ps = conexion.conectar().prepareStatement(sql);
            ps.setInt(1, idAlumno);
            borradoExitoso = ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println("Error al borrar alumno: " + ex.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return borradoExitoso;
    }

    // Este método valida si existe un alumno con el DNI ingresado.
    // Retorna 1 si existe, 0 si no existe.
    public int validarLoginAlumno(alumnoVO alumno) {
        int existe = 0;
        
        ConectarBase conexion = new ConectarBase();
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            String sql = "SELECT COUNT(*) FROM alumno WHERE dni = ? AND email = ?";
            ps = conexion.conectar().prepareStatement(sql);
            ps.setInt(1, alumno.getDni());
            ps.setString(2,alumno.getEmail());
            rs = ps.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                existe = 1;
            }
        } catch (Exception e) {
            System.out.println("Error al validar login: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
    }

    return existe;
}


    



}