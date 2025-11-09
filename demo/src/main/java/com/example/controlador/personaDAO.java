package com.example.controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import com.example.modelo.personaVO;

// Aqui implementamos los métodos CRUD y/o todo lo necesario que relacione libroVO con las operaciones de la base
// CRUD: Create, crear, insertar; Read, leer; Update, actualizar; Delete, borrar
public class personaDAO {

    public int insertarPersona(personaVO nuevoPersona) {

        // Como es un nuevo libro el campo id_libro tiene que ser cero para que el
        // autoincremental de la base le asigne el correspondiente
        nuevoPersona.setIdPersona(0);

        ConectarBase conexion = new ConectarBase();

        String sql = "insert into libros values(?,?,?,?,?,?,?)"; // Sentencia SQL para insertar un nuevo libro.

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // Prepara la
            ps.setInt(1, nuevoPersona.getIdPersona());
            ps.setString(2,nuevoPersona.getNombre());
            ps.setString(3, nuevoPersona.getApellido());
            ps.setInt(4, nuevoPersona.getDni());
            ps.setString(5, nuevoPersona.getEmail());

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys(); // Obtiene el ID generado.
            rs.next(); // Baja una fila del resultset: allí está el id asignado en la base de datos.
            nuevoPersona.setIdPersona(rs.getInt(1)); // Asigna el ID generado al nuevo libro.
        } catch (Exception ex) {
            System.out.println(ex.getMessage()); // Manejo de excepciones genéricas.
        } finally {
            try {
                ps.close();
            } catch (Exception ex) {
            }
        }
        return nuevoPersona.getIdPersona(); // Retorna el ID del nuevo libro o -1 si ocurre un error.
    }

    public int borrarPersona(personaVO persona) {
       
        int borradoExitoso = 0;

        ConectarBase conexion = new ConectarBase();

        String sql = "delete from libros where idPersona = ?"; // Sentencia SQL para insertar un nuevo libro.

        PreparedStatement ps = null;

        try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // Prepara la
            ps.setInt(1, persona.getIdPersona());
            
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

    public int actualizarPersona(personaVO persona) {

    // Se procede a actualizar los atributos del id_libro recibido
        
    int filasActualizadas = 0; // False: no se actualizo

    ConectarBase conexion = new ConectarBase();
        //                              1          2              3         4           5      
    String sql = "update personas set nombre = ?, apellido = ?, dni = ?, email = ?  where idPersona = ? ";// Sentencia SQL para actualizar los atributos del idLibro

    PreparedStatement ps = null;

    try {
            ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // Prepara la
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setInt(3, persona.getDni());
            ps.setString(4, persona.getEmail());
            ps.setInt(5, persona.getIdPersona());
        
            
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
    
    public ArrayList<personaVO> leerPersonas(String filtros){

    ArrayList<personaVO> listaPersonas = new ArrayList<>();

    ConectarBase conexion = new ConectarBase();

    String sql = "select * from libros "; // Sentencia SQL para leer todos los libros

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
            personaVO persona = new personaVO();
            persona.setIdPersona(rs.getInt(1));
            persona.setNombre(rs.getString(2));
            persona.setApellido(rs.getString(3));
            persona.setDni(rs.getInt(4));
            persona.setEmail(rs.getString(5));

            listaPersonas.add(persona);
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
        return listaPersonas;
    }



}