package com.example.vista;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
/*import java.sql.Date;*/

import com.example.controlador.alumnoDAO;
import com.example.controlador.bibliotecarioDAO;
import com.example.controlador.libroDAO;
/*import com.example.controlador.prestamoDAO;*/
import com.example.modelo.alumnoVO;
import com.example.modelo.bibliotecarioVO;
import com.example.modelo.libroVO;
/*import com.example.modelo.prestamoVO;*/

public class menu {

    private static ArrayList<libroVO> listaLibros = new ArrayList<>();
    private static ArrayList<alumnoVO> listaAlumnos = new ArrayList<>();
    private static ArrayList<bibliotecarioVO> listaBibliotecarios = new ArrayList<>();
    /*private static ArrayList<prestamoVO> listaPrestamos = new ArrayList<>();*/

    private static JPanel panelPrincipal;
    private static JPanel panelCentral;

    public static void crearYMostrarGUI() {
        JFrame frame = new JFrame("Sistema de Biblioteca");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);

        panelPrincipal = new JPanel(new BorderLayout());

        // Panel central dinámico
        panelCentral = new JPanel();
        panelCentral.add(new JLabel("Bienvenido al Sistema de Biblioteca", JLabel.CENTER));
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        // Panel lateral izquierdo con botones
        JPanel panelIzquierdo = new JPanel(new GridLayout(7, 1, 10, 10));
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelIzquierdo.setBackground(new Color(230, 230, 250));

        String[] opciones = {"Libros", "Alumnos", "Bibliotecarios", "Préstamos", "Acciones", "Salir"};
        for (String texto : opciones) {
            JButton boton = new JButton(texto);
            boton.setFocusPainted(false);
            boton.setFont(new Font("Arial", Font.BOLD, 14));
            boton.setBackground(new Color(180, 180, 255));
            boton.setForeground(Color.BLACK);
            panelIzquierdo.add(boton);

            boton.addActionListener(e -> {
                switch (texto) {
                    case "Libros" -> mostrarFormularioLibros();
                    case "Alumnos" -> mostrarFormularioAlumnos();
                    case "Bibliotecarios" -> mostrarFormularioBibliotecarios();
                    /*case "Préstamos" -> mostrarFormularioPrestamos();*/
                    case "Acciones" -> JOptionPane.showMessageDialog(frame, "Acciones administrativas");
                    case "Salir" -> {
                        frame.dispose();
                        login.main(null);
                    }
                }
            });
        }

        // Botón Grupo (punto 9 de la consigna)
        JButton btnGrupo = new JButton("Grupo");
        btnGrupo.setFont(new Font("Arial", Font.PLAIN, 12));
        btnGrupo.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                "Integrantes del grupo:\n- Emi\n- Ale\n- Sara\n- Flor\n- Yamile\n- Mai",
                "Grupo", JOptionPane.INFORMATION_MESSAGE);
        });
        panelIzquierdo.add(btnGrupo);

        // Menú superior
        JMenuBar menuBar = new JMenuBar();

        JMenu menuAlumnos = new JMenu("Alumnos");
        JMenuItem itemCargarAlumnos = new JMenuItem("Cargar Alumnos");
        JMenuItem itemListarAlumnos = new JMenuItem("Listar Alumnos");

        itemCargarAlumnos.addActionListener(e -> mostrarFormularioAlumnos());
        itemListarAlumnos.addActionListener(e -> listarAlumnosEnVentana());

        menuAlumnos.add(itemCargarAlumnos);
        menuAlumnos.add(itemListarAlumnos);

        menuBar.add(menuAlumnos);
        frame.setJMenuBar(menuBar);

        panelPrincipal.add(panelIzquierdo, BorderLayout.WEST);
        frame.add(panelPrincipal);
        frame.setVisible(true);
    }

    // Métodos para mostrar formularios
    private static void mostrarFormularioLibros() {
        JFrame frameLibro = new JFrame("Cargar Libro");
        frameLibro.setSize(400, 500);
        frameLibro.setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();
        
        JLabel lblAutor = new JLabel("Autor:");
        JTextField txtAutor = new JTextField();
        
        JLabel lblEditorial = new JLabel("Editorial:");
        JTextField txtEditorial = new JTextField();
        
        JLabel lblIsbn = new JLabel("ISBN:");
        JTextField txtIsbn = new JTextField();
        
        JLabel lblGenero = new JLabel("Género:");
        JTextField txtGenero = new JTextField();
        
        JLabel lblDiscontinuo = new JLabel("Discontinuado:");
        JCheckBox chkDiscontinuo = new JCheckBox();
        
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> {

            String nombre = txtNombre.getText().trim();
            String autor = txtAutor.getText().trim();
            String editorial = txtEditorial.getText().trim();
            String isbnText = txtIsbn.getText().trim();
            String genero = txtGenero.getText().trim();

            String regexTexto ="^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s]+$"; //Solo  letras y espacios
            String regexIsbn = "^\\d{4,6}$"; //isbn de 10 o 13 digitos


            if (!nombre.matches(regexTexto)) {
                 JOptionPane.showMessageDialog(frameLibro, "El nombre solo puede contener letras y espacios");
                 txtNombre.setBackground(Color.yellow);
                 txtNombre.requestFocusInWindow();
                 return;
            } else{
                txtNombre.setBackground(Color.white);    
            }


            if (!autor.matches(regexTexto)) {
                 JOptionPane.showMessageDialog(frameLibro, "El autor solo puede contener letras y espacios");
                 txtAutor.setBackground(Color.ORANGE);
                 txtAutor.requestFocusInWindow();
                 return;
            } else{
                txtAutor.setBackground(Color.white);
            }
            
            
            if (!editorial.matches(regexTexto)) {
                 JOptionPane.showMessageDialog(frameLibro, "La editorial solo puede contener letras y espacios");
                 txtEditorial.setBackground(Color.YELLOW);
                 txtEditorial.requestFocusInWindow();
                 return;
            } else{
                txtEditorial.setBackground(Color.WHITE);
            }
            
            if (!isbnText.matches(regexIsbn)) {
                JOptionPane.showMessageDialog(frameLibro, "El ISBN debe ser numérico de entre 4 y 6 dígitos");
                return;
            }
            
            if (!genero.matches(regexTexto)) {
                JOptionPane.showMessageDialog(frameLibro, "El género solo puede contener letras y espacios");
                txtGenero.setBackground(Color.YELLOW);
                txtGenero.requestFocusInWindow();
                return;
            }else {
                txtGenero.setBackground(Color.WHITE);
            }

            
            libroVO libro = new libroVO();
            libro.setNombre(nombre);
            libro.setAutor(autor);
            libro.setEditorial(editorial);
            libro.setIsbn(Integer.parseInt(isbnText));
            libro.setGenero(genero);
            libro.setDiscontinuo(chkDiscontinuo.isSelected());
            
            libroDAO libroDAO = new libroDAO();

            int idLibro = libroDAO.insertarLibro(libro);
            listaLibros.add(libro);
            if (idLibro > 0) {
                JOptionPane.showMessageDialog(frameLibro, "Libro guardado exitosamente con id: " + idLibro);    
            } else {
                JOptionPane.showMessageDialog(frameLibro, "Libro NO guardado!");
            }
            
            frameLibro.dispose();
        });
        
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(lblAutor);
        panel.add(txtAutor);
        panel.add(lblEditorial);
        panel.add(txtEditorial);
        panel.add(lblIsbn);
        panel.add(txtIsbn);
        panel.add(lblGenero);
        panel.add(txtGenero);
        panel.add(lblDiscontinuo);
        panel.add(chkDiscontinuo);
        panel.add(new JLabel());
        panel.add(btnGuardar);
        
        frameLibro.add(new JScrollPane(panel));
        frameLibro.setVisible(true);
    }

    
    /*private static void borrarLibrosEnVentana(){
        //HAY QUE DESARROLLAR ESTE CODIGO
        System.out.println("Se pidio la acción de borrar un libro");


        JFrame frameBorrarLibro = new JFrame("Borrar Libro indicando Id");
        frameBorrarLibro.setSize(400, 250);
        frameBorrarLibro.setLocationRelativeTo(null);
                
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        JLabel lblIdABorrar = new JLabel("   Id a borrar:");
        JTextField txtIdABorrar = new JTextField();
        
        JButton btnBorrar = new JButton("Borrar");
        btnBorrar.addActionListener(e -> {
            libroVO libro = new libroVO();
            libro.setIdLibro(Integer.parseInt(txtIdABorrar.getText()));
            
            libroDAO libroDAO = new libroDAO();

            int borradoExitoso = libroDAO.borrarLibro(libro);
            
            if (borradoExitoso > 0) {
                JOptionPane.showMessageDialog(frameBorrarLibro, "Libro borrado exitosamente");    
            } else {
                JOptionPane.showMessageDialog(frameBorrarLibro, "Libro NO borrado!");
            }
            
            frameBorrarLibro.dispose();
        });
        
        panel.add(lblIdABorrar);
        panel.add(txtIdABorrar);
        panel.add(new JLabel());
        panel.add(btnBorrar);
        
        frameBorrarLibro.add(new JScrollPane(panel));
        frameBorrarLibro.setVisible(true);
    }*/

    /*private static void editarLibrosEnVentana() {
        System.out.println("Accion de editar requerida");

        JFrame frameLibro = new JFrame("Editar Libro");
        frameLibro.setSize(500, 650);
        frameLibro.setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        JLabel lblIdLibro = new JLabel("ID:");
        JTextField txtIdLibro = new JTextField();

        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();
        
        JLabel lblAutor = new JLabel("Autor:");
        JTextField txtAutor = new JTextField();
        
        JLabel lblEditorial = new JLabel("Editorial:");
        JTextField txtEditorial = new JTextField();
        
        JLabel lblIsbn = new JLabel("ISBN:");
        JTextField txtIsbn = new JTextField();
        
        JLabel lblGenero = new JLabel("Género:");
        JTextField txtGenero = new JTextField();
        
        JLabel lblDiscontinuo = new JLabel("Discontinuado:");
        JCheckBox chkDiscontinuo = new JCheckBox();
        
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> {
                        
            ArrayList<libroVO> libros = new ArrayList<>();
            libroDAO libroDAO = new libroDAO();

            libros = libroDAO.leerLibros("idLibro = " + txtIdLibro.getText());

            if (libros.size() == 0) {
                JOptionPane.showMessageDialog(frameLibro, "No se encontro libro con id: " + txtIdLibro.getText());
            } else {
                JOptionPane.showMessageDialog(frameLibro, "Libro encontrado!");

                libroVO libEncontrado = new libroVO();

                libEncontrado.setNombre(libros.get(0).getNombre());
                libEncontrado.setAutor(libros.get(0).getAutor());
                libEncontrado.setEditorial(libros.get(0).getEditorial());
                libEncontrado.setGenero(libros.get(0).getGenero());
                libEncontrado.setIsbn(libros.get(0).getIsbn());
                libEncontrado.setDiscontinuo(libros.get(0).isDiscontinuo());

                txtNombre.setText(libEncontrado.getNombre());
                txtAutor.setText(libEncontrado.getAutor());
                txtEditorial.setText(libEncontrado.getEditorial());
                txtGenero.setText(libEncontrado.getGenero());
                txtIsbn.setText(libEncontrado.getIsbn()+"");
                if (libEncontrado.isDiscontinuo() == true) {
                    chkDiscontinuo.setEnabled(true);
                }
            }
            //frameLibro.dispose();
        });
        
        panel.add(lblIdLibro);
        panel.add(txtIdLibro);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(lblAutor);
        panel.add(txtAutor);
        panel.add(lblEditorial);
        panel.add(txtEditorial);
        panel.add(lblIsbn);
        panel.add(txtIsbn);
        panel.add(lblGenero);
        panel.add(txtGenero);
        panel.add(lblDiscontinuo);
        panel.add(chkDiscontinuo);
        panel.add(new JLabel());
        panel.add(btnBuscar);
        
        frameLibro.add(new JScrollPane(panel));
        frameLibro.setVisible(true);

    }*/

    /*private static void listarLibrosEnVentana() {
        JFrame frameLista = new JFrame("Listado de Libros");
        frameLista.setSize(600, 400);
        frameLista.setLocationRelativeTo(null);
        
        libroDAO libroDAO = new libroDAO();

        String[] columnNames = {"Id", "Nombre", "Autor", "Editorial", "ISBN", "Género", "Discontinuo"};

        ArrayList<libroVO> listLib = new ArrayList<>();

        listLib = libroDAO.leerLibros(null);

        Object[][] dato = new Object[listLib.size()][7];
        
        for (int i = 0; i < listLib.size(); i++) {
            libroVO libro = listLib.get(i);
            dato[i][0] = libro.getIdLibro();
            dato[i][1] = libro.getNombre();
            dato[i][2] = libro.getAutor();
            dato[i][3] = libro.getEditorial();
            dato[i][4] = libro.getIsbn();
            dato[i][5] = libro.getGenero();
            dato[i][6] = libro.isDiscontinuo() ? "Sí" : "No";
        }
        
        JTable table = new JTable(dato, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        
        frameLista.add(scrollPane);
        frameLista.setVisible(true);
    }*/

    // Implementar métodos similares para alumnos, bibliotecarios y préstamos
    private static void mostrarFormularioAlumnos() {
        panelCentral.removeAll(); // 🔄 Limpia el panel central
        panelCentral.setLayout(new BorderLayout());
    
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Formulario de Alumno"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        
        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField(20);
        
        JLabel lblApellido = new JLabel("Apellido:");
        JTextField txtApellido = new JTextField(20);
        
        JLabel lblDni = new JLabel("DNI:");
        JTextField txtDni = new JTextField(20);

        JLabel lblEmail = new JLabel("Email: ");
        JTextField txtEmail = new JTextField(20);

        JLabel lblnroLegajo = new JLabel("Nro de Legajo: ");
        JTextField txtnroLegajo = new JTextField(20);

        JLabel lblTurno = new JLabel("Turno:");
        // Definicion de opciones únicas para TURNO: hacemos uso de RADIO BUTTON
        JRadioButton turnoManana;
        JRadioButton turnoTarde;
        JRadioButton turnoNoche;
        ButtonGroup grupoTurnos;

        // Opciones de Turno
        turnoManana = new JRadioButton("Mañana", true);
        turnoTarde = new JRadioButton("Tarde");
        turnoNoche = new JRadioButton("Noche");

        // Agrupar los botones de radio
        grupoTurnos = new ButtonGroup();
        grupoTurnos.add(turnoManana);
        grupoTurnos.add(turnoTarde);
        grupoTurnos.add(turnoNoche);
        JPanel panelTurnos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTurnos.add(turnoManana);
        panelTurnos.add(turnoTarde);
        panelTurnos.add(turnoNoche);

        JLabel lblCarrera= new JLabel("Carrera: ");
        JTextField txtCarrera = new JTextField(20);
        
        JButton btnGuardar = new JButton("Guardar");
        // Posicionamiento
        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila; panel.add(lblNombre, gbc);
        gbc.gridx = 1; panel.add(txtNombre, gbc); fila++;

        gbc.gridx = 0; gbc.gridy = fila; panel.add(lblApellido, gbc);
        gbc.gridx = 1; panel.add(txtApellido, gbc); fila++;

        gbc.gridx = 0; gbc.gridy = fila; panel.add(lblDni, gbc);
        gbc.gridx = 1; panel.add(txtDni, gbc); fila++;

        gbc.gridx = 0; gbc.gridy = fila; panel.add(lblEmail, gbc);
        gbc.gridx = 1; panel.add(txtEmail, gbc); fila++;

        gbc.gridx = 0; gbc.gridy = fila; panel.add(lblnroLegajo, gbc);
        gbc.gridx = 1; panel.add(txtnroLegajo, gbc); fila++;

        gbc.gridx = 0; gbc.gridy = fila; panel.add(lblTurno, gbc);
        gbc.gridx = 1; panel.add(panelTurnos, gbc); fila++;

        gbc.gridx = 0; gbc.gridy = fila; panel.add(lblCarrera, gbc);
        gbc.gridx = 1; panel.add(txtCarrera, gbc); fila++;
 
        gbc.gridx = 0; gbc.gridy = fila; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnGuardar, gbc);



        btnGuardar.addActionListener(e -> {
            alumnoVO alumno = new alumnoVO();
            alumno.setNombre(txtNombre.getText());
            alumno.setApellido(txtApellido.getText());
            alumno.setDni(Integer.parseInt(txtDni.getText()));
            alumno.setEmail(txtEmail.getText());
            alumno.setNroLegajo(Integer.parseInt(txtnroLegajo.getText()));

            char turnoSeleccionado = 'M'; //Mañana, a menos que se seleccione otro
            if (turnoTarde.isSelected()){
                turnoSeleccionado ='T';
            }else if (turnoNoche.isSelected()){
                turnoSeleccionado ='N';
            }

            alumno.setTurno(turnoSeleccionado);
            alumno.setCarrera(txtCarrera.getText());


            alumnoDAO alumnoDAO = new alumnoDAO();

            int idAlumno = alumnoDAO.insertarAlumno(alumno);

            listaAlumnos.add(alumno);
            
            if (idAlumno > 0) {
                JOptionPane.showMessageDialog(panelPrincipal, "Alumno guardado exitosamente con id: " + idAlumno);
            } else {
                JOptionPane.showMessageDialog(panelPrincipal, "Alumno NO guardado!");
            }
        });
    
       //---AQUI se arma el orden en que aparecen lo componentes en el panel del fomrulario:
        panel.add(lblNombre); 
        panel.add(txtNombre);
        panel.add(lblApellido);
        panel.add(txtApellido); 
        panel.add(lblDni);
        panel.add(txtDni);
        panel.add(lblEmail);
        panel.add(txtEmail);
        panel.add(lblnroLegajo);
        panel.add(txtnroLegajo);
        //Agrega los botones de radio al panel
        panel.add(lblTurno);
        panel.add(turnoManana);
        panel.add(turnoTarde);
        panel.add(turnoNoche);


        panel.add(lblCarrera);
        panel.add(txtCarrera);
        panel.add(new JLabel());
        panel.add(btnGuardar);


        panelCentral.add(new JScrollPane(panel), BorderLayout.CENTER);
        panelCentral.revalidate(); // 🔄 Actualiza el layout
        panelCentral.repaint();    // 🔄 Refresca la vista

        
    }

    private static void listarAlumnosEnVentana() {
        JFrame frameLista = new JFrame("Listado de Alumnos");
        frameLista.setSize(800, 400);
        frameLista.setLocationRelativeTo(null);
        frameLista.setLayout(new BorderLayout());

        alumnoDAO alumnoDAO = new alumnoDAO();

       String[] columnNames = {"ID", "Nombre", "Apellido", "DNI", "Email", "Legajo", "Turno", "Carrera"};
       ArrayList<alumnoVO> listAlumnos = alumnoDAO.leerAlumnos(null);
       Object[][] datos = new Object[listAlumnos.size()][8];
       for (int i = 0; i < listAlumnos.size(); i++) {
        alumnoVO alumno = listAlumnos.get(i);
        datos[i][0] = alumno.getIdAlumno();
        datos[i][1] = alumno.getNombre();
        datos[i][2] = alumno.getApellido();
        datos[i][3] = alumno.getDni();
        datos[i][4] = alumno.getEmail();
        datos[i][5] = alumno.getNroLegajo();
        datos[i][6] = String.valueOf(alumno.getTurno());
        datos[i][7] = alumno.getCarrera();
    }

    JTable table = new JTable(datos, columnNames);
    JScrollPane scrollPane = new JScrollPane(table);
    frameLista.add(scrollPane, BorderLayout.CENTER);

    // Panel de botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton btnEditar = new JButton("Editar");
    JButton btnEliminar = new JButton("Eliminar");
    panelBotones.add(btnEditar);
    panelBotones.add(btnEliminar);
    frameLista.add(panelBotones, BorderLayout.SOUTH);

    // Acción Eliminar
    btnEliminar.addActionListener(e -> {
        int filaSeleccionada = table.getSelectedRow();
        if (filaSeleccionada >= 0) {
            int idAlumno = (int) table.getValueAt(filaSeleccionada, 0);
            int confirm = JOptionPane.showConfirmDialog(frameLista,
                "¿Estás seguro que querés eliminar el alumno con ID " + idAlumno + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                boolean eliminado = alumnoDAO.eliminarAlumno(idAlumno);
                if (eliminado) {
                    JOptionPane.showMessageDialog(frameLista, "Alumno eliminado correctamente.");
                    frameLista.dispose();
                    listarAlumnosEnVentana(); // recarga la tabla
                } else {
                    JOptionPane.showMessageDialog(frameLista, "No se pudo eliminar el alumno.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(frameLista, "Seleccioná una fila para eliminar.");
        }
    });

      // Acción Editar
    btnEditar.addActionListener(e -> {
        int filaSeleccionada = table.getSelectedRow();
        if (filaSeleccionada >= 0) {
            int idAlumno = (int) table.getValueAt(filaSeleccionada, 0);
            alumnoVO alumno = alumnoDAO.buscarAlumnoPorId(idAlumno);
            if (alumno != null) {
                mostrarFormularioEdicionAlumno(alumno, frameLista); // método aparte
            }
        } else {
            JOptionPane.showMessageDialog(frameLista, "Seleccioná una fila para editar.");
        }
    });

    frameLista.setVisible(true);
}
    private static void mostrarFormularioBibliotecarios() {
        JFrame frameBibliotecario = new JFrame("Cargar Bibliotecario");
        frameBibliotecario.setSize(400, 400);
        frameBibliotecario.setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();

        JLabel lblApellido = new JLabel("Apellido:");
        JTextField txtApellido = new JTextField();
        
        JLabel lblDni = new JLabel("DNI:");
        JTextField txtDni = new JTextField();
        
        JLabel lblEmail = new JLabel("Email:");
        JTextField txtEmail = new JTextField();
        
        JLabel lblNroEmpleado = new JLabel("Nro de Empleado:");
        JTextField txtNroEmpleado = new JTextField();
        
        JLabel lblTurno = new JLabel("Turno (M/T/N):");
        JTextField txtTurno = new JTextField();
        
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> {
            bibliotecarioVO bibliotecario = new bibliotecarioVO();
            bibliotecario.setNombre(txtNombre.getText());
            bibliotecario.setApellido(txtApellido.getText());
            bibliotecario.setDni(Integer.parseInt(txtDni.getText()));
            bibliotecario.setEmail(txtEmail.getText());
            bibliotecario.setNroEmpleado(Integer.parseInt(txtNroEmpleado.getText()));
            bibliotecario.setTurno(txtTurno.getText().charAt(0));
                
            bibliotecarioDAO bibliotecarioDAO = new bibliotecarioDAO();
            int IdBibliotecario = bibliotecarioDAO.insertarBibliotecario(bibliotecario);
            listaBibliotecarios.add(bibliotecario);

                
            if (IdBibliotecario > 0) {
                JOptionPane.showMessageDialog(frameBibliotecario, "Bibliotecario guardado exitosamente con id: " + IdBibliotecario);
            } else {
                JOptionPane.showMessageDialog(frameBibliotecario, "Bibliotecario NO guardado!");
            }
            frameBibliotecario.dispose();
        });
        panel.add(lblNombre); 
        panel.add(txtNombre);
        panel.add(lblApellido); 
        panel.add(txtApellido);
        panel.add(lblDni); 
        panel.add(txtDni);
        panel.add(lblEmail); 
        panel.add(txtEmail);
        panel.add(lblNroEmpleado); 
        panel.add(txtNroEmpleado);
        panel.add(lblTurno);
        panel.add(txtTurno);
        panel.add(new JLabel());
        panel.add(btnGuardar);
        
        frameBibliotecario.add(new JScrollPane(panel));
        frameBibliotecario.setVisible(true);
    }

    /* private static void listarBibliotecariosEnVentana() {
        JFrame frameLista = new JFrame("Listado de Bibliotecarios");
        frameLista.setSize(600, 400);
        frameLista.setLocationRelativeTo(null);
        
        bibliotecarioDAO dao = new bibliotecarioDAO();
        
        String[] columnNames = {"ID", "Nombre", "Apellido", "DNI", "Email", "Nro Empleado", "Turno"};
        ArrayList<bibliotecarioVO> lista = dao.leerBibliotecarios(null);
    
        Object[][] datos = new Object[lista.size()][7];
        
        for (int i = 0; i < lista.size(); i++) {
            bibliotecarioVO b = lista.get(i);
            datos[i][0] = b.getIdBibliotecario();
            datos[i][1] = b.getNombre();
            datos[i][2] = b.getApellido();
            datos[i][3] = b.getDni();
            datos[i][4] = b.getEmail();
            datos[i][5] = b.getNroEmpleado();
            datos[i][6] = String.valueOf(b.getTurno());
        }

       
        
        JTable table = new JTable(datos, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        frameLista.add(scrollPane);
        frameLista.setVisible(true);
    }*/
    
    
    /*private static void mostrarFormularioPrestamos() {
        JFrame framePrestamo = new JFrame("Registrar Préstamo");
        framePrestamo.setSize(500, 300);
        framePrestamo.setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        //combo box para selecionnar bibliotecario
        JLabel lblIdBibliotecario = new JLabel("Bibliotecario:");
        JComboBox<String> cbBibliotecarios = new JComboBox<>();

        for (bibliotecarioVO b : listaBibliotecarios) {
            cbBibliotecarios.addItem(b.getNombre() + " " + b.getApellido());
        }
        
        //Combo box para seleccionar libro
        JLabel lblIdLibro = new JLabel("Libro:");
        JComboBox<String> cbLibros = new JComboBox<>();

        //Intancio el DAO
        libroDAO libDAO = new libroDAO();

        //Declaro un ArrayList<libroVO> y lo cargo el ArrayList listaLibros con leerLibros
        ArrayList<libroVO> listaLibros =libDAO.leerLibros(null);

        for (libroVO l : libDAO.leerLibros(null)){
            cbLibros.addItem(l.getNombre());
        }

        //Combo box para seleccionar alumno 
        JLabel lblIdAlumno = new JLabel("Alumno:");
        JComboBox<String> cbAlumnos = new JComboBox<>();
        for(alumnoVO a : listaAlumnos) {
            cbAlumnos.addItem(a.getNombre() + " " + a.getApellido());
        }

        JButton btnRegistrar = new JButton("Registrar Prestamos");
        btnRegistrar.addActionListener(e -> {
            int indiceBiblio = cbBibliotecarios.getSelectedIndex();
            int indiceLibro = cbLibros.getSelectedIndex();
            int indiceAlumno = cbAlumnos.getSelectedIndex();

            if (indiceBiblio >= 0 && indiceLibro >= 0 && indiceAlumno >= 0) {
                prestamoVO prestamoLibro = new prestamoVO(
                    0,
                    listaBibliotecarios.get(indiceBiblio),
                    listaLibros.get(indiceLibro),
                    listaAlumnos.get(indiceAlumno),
                    new Date(),
                    null
                );
                listaPrestamos.add(prestamoLibro);
                JOptionPane.showMessageDialog(framePrestamo, "Prestamos registrado exitosamente!");
                framePrestamo.dispose();
            } else{
                JOptionPane.showMessageDialog(framePrestamo, "Debe seleccionar bibliotecario, libro y alumno", "Error", JOptionPane.ERROR_MESSAGE);
            }
 
        });

        panel.add(lblIdBibliotecario);
        panel.add(cbBibliotecarios);
        panel.add(lblIdLibro);
        panel.add(cbLibros);
        panel.add(lblIdAlumno);
        panel.add(cbAlumnos);
        panel.add(new JLabel());
        panel.add(btnRegistrar);
        
        framePrestamo.add(panel);
        framePrestamo.setVisible(true);

    }*/
   

    //private static void listarPrestamosEnVentana() {
        //JFrame frameLista = new JFrame("Listado de Préstamos");
        //frameLista.setSize(800, 400);
        /*frameLista.setLocationRelativeTo(null);
        
        String[] columnNames = {"Bibliotecario", "Alumno", "Libro", "Fecha Préstamo", "Fecha Devolución"};
        Object[][] data = new Object[listaPrestamos.size()][5];
        
        for (int i = 0; i < listaPrestamos.size(); i++) {
            prestamoVO p = listaPrestamos.get(i);
            data[i][0] = p.getBibliotecario().getNombre() + " " + p.getBibliotecario().getApellido();
            data[i][1] = p.getAlumno().getNombre() + " " + p.getAlumno().getApellido();
            data[i][2] = p.getLibro().getNombre();
            data[i][3] = p.getFechaPrestamo();
            data[i][4] = p.getFechaDevolucion() != null ? p.getFechaDevolucion() : "Pendiente";
        }
        
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        
        frameLista.add(scrollPane);
        frameLista.setVisible(true);
    }*/

    public static void volverLogin() {
        System.out.println("volver");
        //frameMenu.setVisible(false);
        login.main(null);
    }
}