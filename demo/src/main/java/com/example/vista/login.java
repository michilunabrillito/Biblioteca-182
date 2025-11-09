package com.example.vista;

import javax.swing.*;
import java.awt.*;

import com.example.controlador.alumnoDAO;
import com.example.modelo.alumnoVO;

public class login {

    public static void main(String[] args) {
        // Punto de entrada del sistema. Se invoca la interfaz de login.
        SwingUtilities.invokeLater(() -> {
            crearYMostrarGUILogin();
        });
    }

    // Este método construye la interfaz gráfica del login y valida el acceso del alumno.
    // Si el DNI y el Gmail existen en la base, se abre el menú principal.
    private static void crearYMostrarGUILogin() {
        JFrame frameLogin = new JFrame("LOGIN al Sistema de la Biblioteca del ISFT 182");
        frameLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameLogin.setSize(500, 400);
        frameLogin.setLocationRelativeTo(null);

        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // Etiqueta de bienvenida
        JLabel lblBienvenida = new JLabel("Control de Acceso al Sistema de Biblioteca", JLabel.CENTER);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(lblBienvenida, BorderLayout.NORTH);

        // Panel central con campos de ingreso
        JPanel panel = new JPanel(new GridLayout(0, 2, 20, 20));

        JLabel lblDni = new JLabel("DNI:");
        lblDni.setHorizontalAlignment(SwingConstants.RIGHT);
        JTextField txtDni = new JTextField();
        txtDni.setHorizontalAlignment(SwingConstants.LEFT);

        JLabel lblEmail = new JLabel("Gmail:");
        lblEmail.setHorizontalAlignment(SwingConstants.RIGHT);
        JTextField txtEmail = new JTextField();
        txtEmail.setHorizontalAlignment(SwingConstants.LEFT);

        JButton btnLogin = new JButton("LOGIN");
        JButton btnGrupo = new JButton("Grupo");

        // Acción del botón LOGIN
        btnLogin.addActionListener(e -> {
            // Validación de formato de DNI
            try {
                int dniIngresado = Integer.parseInt(txtDni.getText());
                String emailIngresado = txtEmail.getText();

                // Se construye el objeto alumnoVO con los datos ingresados
                alumnoVO alumnoLogin = new alumnoVO();
                alumnoLogin.setDni(dniIngresado);
                alumnoLogin.setEmail(emailIngresado);

                // Se invoca al DAO para validar si el alumno existe
                alumnoDAO aluDAO = new alumnoDAO();
                int existe = aluDAO.validarLoginAlumno(alumnoLogin);

                if (existe == 0) {
                    // Si no existe, se muestra mensaje de error
                    JOptionPane.showMessageDialog(frameLogin, "Login incorrecto!", "Verifique!", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Si existe, se abre el menú principal
                    JOptionPane.showMessageDialog(frameLogin, "Login correcto!");
                    frameLogin.dispose();
                    menu.crearYMostrarGUI();
                }

            } catch (NumberFormatException ex) {
                // Si el DNI no es numérico, se muestra advertencia
                JOptionPane.showMessageDialog(frameLogin, "Ingrese un DNI válido (solo números)", "Error de formato", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Acción del botón Grupo (punto 9 de la consigna)
        btnGrupo.addActionListener(e -> {
            JOptionPane.showMessageDialog(frameLogin,
                "Integrantes del grupo:\n- Emi\n- Ale\n- Sara\n- Flor\n- Yamile\n- Mai",
                "Grupo", JOptionPane.INFORMATION_MESSAGE);
        });

        // Armado del panel con los componentes
        panel.add(lblDni);
        panel.add(txtDni);
        panel.add(lblEmail);
        panel.add(txtEmail);
        panel.add(btnGrupo);
        panel.add(btnLogin);
        panelPrincipal.add(panel, BorderLayout.CENTER);

        frameLogin.add(panelPrincipal);
        frameLogin.setVisible(true);
    }
}