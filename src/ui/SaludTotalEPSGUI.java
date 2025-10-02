package ui;

import servicios.SistemaCitas;
import modelos.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SaludTotalEPSGUI {
    private static SistemaCitas sistema = new SistemaCitas();
    private static Paciente pacienteLogueado;
    private static JFrame framePrincipal;

    public static void main(String[] args) {
        configurarCierreAplicacion();

        SwingUtilities.invokeLater(() -> {
            crearVentanaLogin();
        });
    }


    private static void configurarCierreAplicacion() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            sistema.guardarAlSalir();
        }));
    }

    public static void crearVentanaLogin() {
        JFrame frame = new JFrame("Salud Total EPS");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Color.WHITE);

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título superior
        JLabel titulo = new JLabel("Salud Total EPS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(0, 102, 204));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Panel central con formulario
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        // Subtítulo
        JLabel subtitulo = new JLabel("TU SALUD, NUESTRO COMPROMISO");
        subtitulo.setFont(new Font("Arial", Font.BOLD, 16));
        subtitulo.setForeground(new Color(0, 102, 204));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(subtitulo);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));

        JLabel lblAcceso = new JLabel("Accede a tus servicios fácil y rápido");
        lblAcceso.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAcceso.setForeground(Color.GRAY);
        lblAcceso.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(lblAcceso);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));

        // Sección Iniciar Sesión
        JLabel lblIniciarSesion = new JLabel("INICIAR SESIÓN");
        lblIniciarSesion.setFont(new Font("Arial", Font.BOLD, 18));
        lblIniciarSesion.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(lblIniciarSesion);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));

        // Campos del formulario
        JPanel panelCampos = new JPanel();
        panelCampos.setLayout(new GridLayout(4, 1, 10, 15));
        panelCampos.setBackground(Color.WHITE);
        panelCampos.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblId = new JLabel("Número de identificación:");
        JTextField txtId = new JTextField(20);

        JLabel lblPassword = new JLabel("Contraseña:");
        JPasswordField txtPassword = new JPasswordField(20);

        panelCampos.add(lblId);
        panelCampos.add(txtId);
        panelCampos.add(lblPassword);
        panelCampos.add(txtPassword);

        panelCentral.add(panelCampos);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.setBackground(Color.WHITE);

        JButton btnCrearCuenta = new JButton("Crear Cuenta");
        btnCrearCuenta.setBackground(new Color(0, 102, 204));
        btnCrearCuenta.setForeground(Color.WHITE);
        btnCrearCuenta.setFont(new Font("Arial", Font.BOLD, 14));
        btnCrearCuenta.setPreferredSize(new Dimension(150, 35));

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(34, 139, 34));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 14));
        btnIngresar.setPreferredSize(new Dimension(150, 35));

        panelBotones.add(btnCrearCuenta);
        panelBotones.add(btnIngresar);
        panelBotones.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelCentral.add(panelBotones);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));

        // Información adicional
        JLabel lblMasInfo = new JLabel("Mas información...");
        lblMasInfo.setFont(new Font("Arial", Font.PLAIN, 12));
        lblMasInfo.setForeground(Color.GRAY);
        lblMasInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(lblMasInfo);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        // Action Listeners
        btnIngresar.addActionListener(e -> {
            String id = txtId.getText();
            String password = new String(txtPassword.getPassword());

            if (sistema.autenticarPaciente(id, password)) {
                pacienteLogueado = sistema.buscarPaciente(id);
                JOptionPane.showMessageDialog(frame, "¡Login exitoso! Bienvenido " + pacienteLogueado.getNombre());
                frame.dispose();
                crearVentanaPrincipal();
            } else {
                JOptionPane.showMessageDialog(frame, "Credenciales incorrectas", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnCrearCuenta.addActionListener(e -> {
            frame.dispose();
            crearVentanaRegistro();
        });

        frame.add(panelPrincipal);
        frame.setVisible(true);
    }

    public static void crearVentanaRegistro() {
        JFrame frame = new JFrame("Salud Total EPS");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 700);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Color.WHITE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("Salud Total EPS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(0, 102, 204));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Panel central
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel lblTitulo = new JLabel("INICIAR SESIÓN");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(lblTitulo);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel lblCrearCuenta = new JLabel("Crear Cuenta");
        lblCrearCuenta.setFont(new Font("Arial", Font.BOLD, 14));
        lblCrearCuenta.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(lblCrearCuenta);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));

        // Campos del formulario
        String[] labels = {
                "Número de identificación:", "Fecha de Nacimiento (DD/MM/YYYY):",
                "Correo:", "Nombre:", "Apellido:", "Contraseña:", "Teléfono:"
        };

        JTextField[] campos = new JTextField[labels.length];

        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setAlignmentX(Component.LEFT_ALIGNMENT);
            panelCentral.add(label);

            campos[i] = new JTextField(20);
            campos[i].setMaximumSize(new Dimension(400, 30));
            panelCentral.add(campos[i]);
            panelCentral.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));

        // Línea separadora
        JSeparator separador = new JSeparator();
        separador.setMaximumSize(new Dimension(400, 1));
        panelCentral.add(separador);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));

        // Lema
        JLabel lema = new JLabel("TU SALUD, NUESTRO COMPROMISO");
        lema.setFont(new Font("Arial", Font.BOLD, 16));
        lema.setForeground(new Color(0, 102, 204));
        lema.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(lema);

        JLabel lblAcceso = new JLabel("Accede a tus servicios fácil y rápido");
        lblAcceso.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAcceso.setForeground(Color.GRAY);
        lblAcceso.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(lblAcceso);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));

        // Botón Ingresar
        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(34, 139, 34));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 14));
        btnIngresar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnIngresar.setPreferredSize(new Dimension(150, 35));
        btnIngresar.setMaximumSize(new Dimension(150, 35));

        panelCentral.add(btnIngresar);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        // Action Listeners
        btnIngresar.addActionListener(e -> {
            try {
                String id = campos[0].getText();
                String fechaNacimiento = campos[1].getText();
                String email = campos[2].getText();
                String nombre = campos[3].getText();
                String apellido = campos[4].getText();
                String password = campos[5].getText();
                String telefono = campos[6].getText();

                if (id.isEmpty() || fechaNacimiento.isEmpty() || email.isEmpty() ||
                        nombre.isEmpty() || apellido.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Paciente nuevoPaciente = new Paciente(id, password, nombre, apellido, fechaNacimiento, email, telefono);
                sistema.agregarPaciente(nuevoPaciente);

                JOptionPane.showMessageDialog(frame, "¡Cuenta creada exitosamente! Ahora puede iniciar sesión.");
                frame.dispose();
                crearVentanaLogin();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error al crear la cuenta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(panelPrincipal);
        frame.setVisible(true);
    }

    public static void crearVentanaPrincipal() {
        framePrincipal = new JFrame("Salud Total EPS");
        framePrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        framePrincipal.setSize(600, 500);
        framePrincipal.setLocationRelativeTo(null);
        framePrincipal.getContentPane().setBackground(Color.WHITE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel titulo = new JLabel("Salud Total EPS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 102, 204));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Panel central con botones
        JPanel panelCentral = new JPanel(new GridLayout(2, 2, 20, 20));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        // Crear botones del menú
        JButton btnAgendar = crearBotonMenu("AGENDAR CITA");
        JButton btnCancelar = crearBotonMenu("CANCELAR CITA");
        JButton btnReasignar = crearBotonMenu("REASIGNAR CITA");
        JButton btnMisCitas = crearBotonMenu("MIS CITAS");

        panelCentral.add(btnAgendar);
        panelCentral.add(btnCancelar);
        panelCentral.add(btnReasignar);
        panelCentral.add(btnMisCitas);

        // Panel inferior con autores
        JPanel panelInferior = new JPanel(new FlowLayout());
        panelInferior.setBackground(Color.WHITE);
        panelInferior.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JLabel lblAutores = new JLabel("Antonio Ruiz Pira - Dylan Roa Rodriguez");
        lblAutores.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAutores.setForeground(Color.GRAY);
        panelInferior.add(lblAutores);

        // Action Listeners
        btnAgendar.addActionListener(e -> crearVentanaAgendarCita());
        btnCancelar.addActionListener(e -> crearVentanaCancelarCita());
        btnReasignar.addActionListener(e -> crearVentanaReasignarCita());
        btnMisCitas.addActionListener(e -> crearVentanaMisCitas());

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        framePrincipal.add(panelPrincipal);
        framePrincipal.setVisible(true);
    }

    private static JButton crearBotonMenu(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(new Color(0, 102, 204));
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setPreferredSize(new Dimension(200, 80));
        boton.setFocusPainted(false);
        return boton;
    }

    public static void crearVentanaAgendarCita() {
        JFrame frame = new JFrame("Salud Total EPS - Agendar Cita");
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(framePrincipal);
        frame.getContentPane().setBackground(Color.WHITE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("Agendar Cita", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(0, 102, 204));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Panel del formulario
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 15, 15));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Campos del formulario
        panelFormulario.add(new JLabel("Especialidad De la cita:"));
        JComboBox<String> comboEspecialidades = new JComboBox<>();
        for (Especialidad esp : sistema.getEspecialidades()) {
            comboEspecialidades.addItem(esp.getNombre());
        }
        panelFormulario.add(comboEspecialidades);

        panelFormulario.add(new JLabel("Fecha De La Cita:"));
        JTextField txtFecha = new JTextField();
        panelFormulario.add(txtFecha);

        panelFormulario.add(new JLabel("Hora de la cita:"));
        JTextField txtHora = new JTextField();
        panelFormulario.add(txtHora);

        panelFormulario.add(new JLabel("Medico disponible:"));
        JComboBox<String> comboMedicos = new JComboBox<>();
        panelFormulario.add(comboMedicos);

        // Actualizar médicos cuando cambie la especialidad
        comboEspecialidades.addActionListener(e -> {
            comboMedicos.removeAllItems();
            String especialidadSeleccionada = (String) comboEspecialidades.getSelectedItem();
            Especialidad espSeleccionada = null;
            for (Especialidad esp : sistema.getEspecialidades()) {
                if (esp.getNombre().equals(especialidadSeleccionada)) {
                    espSeleccionada = esp;
                    break;
                }
            }
            if (espSeleccionada != null) {
                java.util.List<Medico> medicos = sistema.getMedicosPorEspecialidad(espSeleccionada);
                for (Medico med : medicos) {
                    comboMedicos.addItem("Dr. " + med.getNombre());
                }
            }
        });

        if (comboEspecialidades.getItemCount() > 0) {
            comboEspecialidades.setSelectedIndex(0);
        }

        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        // Panel inferior con botones y autores
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);

        // Botones de navegación
        JPanel panelBotonesNav = new JPanel(new FlowLayout());
        panelBotonesNav.setBackground(Color.WHITE);

        String[] textosBotones = {"Agendar Cita", "Cancelar Cita", "Reasignar Cita", "Mis Citas"};
        for (String texto : textosBotones) {
            JButton boton = new JButton(texto);
            boton.setBackground(new Color(0, 102, 204));
            boton.setForeground(Color.WHITE);
            boton.setFont(new Font("Arial", Font.BOLD, 12));
            boton.setPreferredSize(new Dimension(120, 30));

            switch (texto) {
                case "Agendar Cita": boton.addActionListener(e -> {}); break;
                case "Cancelar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaCancelarCita(); }); break;
                case "Reasignar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaReasignarCita(); }); break;
                case "Mis Citas": boton.addActionListener(e -> { frame.dispose(); crearVentanaMisCitas(); }); break;
            }

            panelBotonesNav.add(boton);
        }

        panelInferior.add(panelBotonesNav, BorderLayout.NORTH);

        // Autores
        JPanel panelAutores = new JPanel(new FlowLayout());
        panelAutores.setBackground(Color.WHITE);
        JLabel lblAutores = new JLabel("Antonio Ruiz Pira - Dylan Roa Rodriguez");
        lblAutores.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAutores.setForeground(Color.GRAY);
        panelAutores.add(lblAutores);

        panelInferior.add(panelAutores, BorderLayout.CENTER);

        // Botón Agendar
        JButton btnAgendar = new JButton("Agendar Cita");
        btnAgendar.setBackground(new Color(34, 139, 34));
        btnAgendar.setForeground(Color.WHITE);
        btnAgendar.setFont(new Font("Arial", Font.BOLD, 14));
        btnAgendar.setPreferredSize(new Dimension(150, 35));

        JPanel panelBotonAgendar = new JPanel(new FlowLayout());
        panelBotonAgendar.setBackground(Color.WHITE);
        panelBotonAgendar.add(btnAgendar);

        panelInferior.add(panelBotonAgendar, BorderLayout.SOUTH);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        // Action Listener para agendar cita
        btnAgendar.addActionListener(e -> {
            try {
                String especialidadStr = (String) comboEspecialidades.getSelectedItem();
                String medicoStr = (String) comboMedicos.getSelectedItem();
                String fecha = txtFecha.getText();
                String hora = txtHora.getText();

                if (fecha.isEmpty() || hora.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Fecha y hora son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Medico medicoSeleccionado = null;
                for (Medico med : sistema.getMedicos()) {
                    if (("Dr. " + med.getNombre()).equals(medicoStr)) {
                        medicoSeleccionado = med;
                        break;
                    }
                }

                if (medicoSeleccionado != null) {
                    Cita nuevaCita = new Cita(pacienteLogueado, medicoSeleccionado, fecha, hora);
                    if (sistema.agendarCita(nuevaCita)) {
                        JOptionPane.showMessageDialog(frame, "¡Cita agendada exitosamente!");
                        sistema.enviarEmailConfirmacion(pacienteLogueado, nuevaCita);
                        frame.dispose();
                    } else {
                        JOptionPane.showMessageDialog(frame, "No se pudo agendar la cita. Horario no disponible.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(panelPrincipal);
        frame.setVisible(true);
    }

    public static void crearVentanaCancelarCita() {
        JFrame frame = new JFrame("Salud Total EPS - Cancelar Cita");
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(framePrincipal);
        frame.getContentPane().setBackground(Color.WHITE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("Cancelar Cita", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(0, 102, 204));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Panel central
        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        java.util.List<Cita> citasPaciente = sistema.getCitasPorPaciente(pacienteLogueado);

        if (citasPaciente.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No tiene citas programadas");
            frame.dispose();
            return;
        }

        // Lista de citas
        String[] citasArray = new String[citasPaciente.size()];
        for (int i = 0; i < citasPaciente.size(); i++) {
            citasArray[i] = citasPaciente.get(i).getInfoCita();
        }

        JList<String> listaCitas = new JList<>(citasArray);
        JScrollPane scrollPane = new JScrollPane(listaCitas);
        panelCentral.add(new JLabel("Tus Citas:"), BorderLayout.NORTH);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        // Panel para razón
        JPanel panelRazon = new JPanel(new BorderLayout());
        panelRazon.setBackground(Color.WHITE);
        panelRazon.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        panelRazon.add(new JLabel("Razon por la cual cancela:"), BorderLayout.NORTH);
        JTextField txtRazon = new JTextField();
        panelRazon.add(txtRazon, BorderLayout.CENTER);

        panelCentral.add(panelRazon, BorderLayout.SOUTH);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);

        // Botones de navegación
        JPanel panelBotonesNav = new JPanel(new FlowLayout());
        panelBotonesNav.setBackground(Color.WHITE);

        String[] textosBotones = {"Agendar Cita", "Cancelar Cita", "Reasignar Cita", "Mis Citas"};
        for (String texto : textosBotones) {
            JButton boton = new JButton(texto);
            boton.setBackground(new Color(0, 102, 204));
            boton.setForeground(Color.WHITE);
            boton.setFont(new Font("Arial", Font.BOLD, 12));
            boton.setPreferredSize(new Dimension(120, 30));

            switch (texto) {
                case "Agendar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaAgendarCita(); }); break;
                case "Cancelar Cita": boton.addActionListener(e -> {}); break;
                case "Reasignar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaReasignarCita(); }); break;
                case "Mis Citas": boton.addActionListener(e -> { frame.dispose(); crearVentanaMisCitas(); }); break;
            }

            panelBotonesNav.add(boton);
        }

        panelInferior.add(panelBotonesNav, BorderLayout.NORTH);

        // Autores
        JPanel panelAutores = new JPanel(new FlowLayout());
        panelAutores.setBackground(Color.WHITE);
        JLabel lblAutores = new JLabel("Antonio Ruiz Pira - Dylan Roa Rodriguez");
        lblAutores.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAutores.setForeground(Color.GRAY);
        panelAutores.add(lblAutores);

        panelInferior.add(panelAutores, BorderLayout.CENTER);

        // Botón Cancelar
        JButton btnCancelar = new JButton("Cancelar Cita");
        btnCancelar.setBackground(new Color(178, 34, 34));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancelar.setPreferredSize(new Dimension(150, 35));

        JPanel panelBotonCancelar = new JPanel(new FlowLayout());
        panelBotonCancelar.setBackground(Color.WHITE);
        panelBotonCancelar.add(btnCancelar);

        panelInferior.add(panelBotonCancelar, BorderLayout.SOUTH);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        // Action Listener para cancelar cita
        btnCancelar.addActionListener(e -> {
            int selectedIndex = listaCitas.getSelectedIndex();
            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(frame, "Seleccione una cita", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String razon = txtRazon.getText();
            if (razon.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Ingrese la razón de cancelación", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cita citaSeleccionada = citasPaciente.get(selectedIndex);
            if (sistema.cancelarCita(citaSeleccionada, razon)) {
                JOptionPane.showMessageDialog(frame, "Cita cancelada exitosamente");
                frame.dispose();
            }
        });

        frame.add(panelPrincipal);
        frame.setVisible(true);
    }

    public static void crearVentanaReasignarCita() {
        JFrame frame = new JFrame("Salud Total EPS - Reasignar Cita");
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(framePrincipal);
        frame.getContentPane().setBackground(Color.WHITE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("Reasignar Cita", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(0, 102, 204));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Panel del formulario
        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 15, 15));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Campos del formulario
        panelFormulario.add(new JLabel("Nueva fecha De La Cita:"));
        JTextField txtNuevaFecha = new JTextField();
        panelFormulario.add(txtNuevaFecha);

        panelFormulario.add(new JLabel("Nueva hora de la cita:"));
        JTextField txtNuevaHora = new JTextField();
        panelFormulario.add(txtNuevaHora);

        panelFormulario.add(new JLabel("Medico disponible:"));
        JComboBox<String> comboMedicos = new JComboBox<>();
        for (Medico med : sistema.getMedicos()) {
            comboMedicos.addItem("Dr. " + med.getNombre());
        }
        panelFormulario.add(comboMedicos);

        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);

        // Botones de navegación
        JPanel panelBotonesNav = new JPanel(new FlowLayout());
        panelBotonesNav.setBackground(Color.WHITE);

        String[] textosBotones = {"Agendar Cita", "Cancelar Cita", "Reasignar Cita", "Mis Citas"};
        for (String texto : textosBotones) {
            JButton boton = new JButton(texto);
            boton.setBackground(new Color(0, 102, 204));
            boton.setForeground(Color.WHITE);
            boton.setFont(new Font("Arial", Font.BOLD, 12));
            boton.setPreferredSize(new Dimension(120, 30));

            switch (texto) {
                case "Agendar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaAgendarCita(); }); break;
                case "Cancelar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaCancelarCita(); }); break;
                case "Reasignar Cita": boton.addActionListener(e -> {}); break;
                case "Mis Citas": boton.addActionListener(e -> { frame.dispose(); crearVentanaMisCitas(); }); break;
            }

            panelBotonesNav.add(boton);
        }

        panelInferior.add(panelBotonesNav, BorderLayout.NORTH);

        // Autores
        JPanel panelAutores = new JPanel(new FlowLayout());
        panelAutores.setBackground(Color.WHITE);
        JLabel lblAutores = new JLabel("Antonio Ruiz Pira - Dylan Roa Rodriguez");
        lblAutores.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAutores.setForeground(Color.GRAY);
        panelAutores.add(lblAutores);

        panelInferior.add(panelAutores, BorderLayout.CENTER);

        // Botón Reasignar
        JButton btnReasignar = new JButton("Reasignar Cita");
        btnReasignar.setBackground(new Color(255, 140, 0));
        btnReasignar.setForeground(Color.WHITE);
        btnReasignar.setFont(new Font("Arial", Font.BOLD, 14));
        btnReasignar.setPreferredSize(new Dimension(150, 35));

        JPanel panelBotonReasignar = new JPanel(new FlowLayout());
        panelBotonReasignar.setBackground(Color.WHITE);
        panelBotonReasignar.add(btnReasignar);

        panelInferior.add(panelBotonReasignar, BorderLayout.SOUTH);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        // Action Listener para reasignar cita
        btnReasignar.addActionListener(e -> {
            String nuevaFecha = txtNuevaFecha.getText();
            String nuevaHora = txtNuevaHora.getText();

            if (nuevaFecha.isEmpty() || nuevaHora.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Nueva fecha y hora son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Para reasignar necesitamos una cita existente
            java.util.List<Cita> citasPaciente = sistema.getCitasPorPaciente(pacienteLogueado);
            if (citasPaciente.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No tiene citas para reasignar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Por simplicidad, reasignamos la primera cita
            Cita citaOriginal = citasPaciente.get(0);
            if (sistema.reasignarCita(citaOriginal, nuevaFecha, nuevaHora)) {
                JOptionPane.showMessageDialog(frame, "Cita reasignada exitosamente");
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "No se pudo reasignar la cita. Horario no disponible.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(panelPrincipal);
        frame.setVisible(true);
    }

    public static void crearVentanaMisCitas() {
        JFrame frame = new JFrame("Salud Total EPS - Mis Citas");
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(framePrincipal);
        frame.getContentPane().setBackground(Color.WHITE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("Mis Citas", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(0, 102, 204));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        java.util.List<Cita> citasPaciente = sistema.getCitasPorPaciente(pacienteLogueado);

        if (citasPaciente.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No tiene citas programadas");
            frame.dispose();
            return;
        }

        // Crear tabla de citas
        String[] columnas = {"Médico", "Especialidad", "Fecha", "Hora"};
        Object[][] datos = new Object[citasPaciente.size()][4];

        for (int i = 0; i < citasPaciente.size(); i++) {
            Cita cita = citasPaciente.get(i);
            datos[i][0] = "Dr. " + cita.getMedico().getNombre();
            datos[i][1] = cita.getMedico().getEspecialidad().getNombre();
            datos[i][2] = cita.getFecha();
            datos[i][3] = cita.getHoraInicio();
        }

        JTable tablaCitas = new JTable(datos, columnas);
        JScrollPane scrollPane = new JScrollPane(tablaCitas);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);

        // Botones de navegación
        JPanel panelBotonesNav = new JPanel(new FlowLayout());
        panelBotonesNav.setBackground(Color.WHITE);

        String[] textosBotones = {"Agendar Cita", "Cancelar Cita", "Reasignar Cita", "Mis Citas"};
        for (String texto : textosBotones) {
            JButton boton = new JButton(texto);
            boton.setBackground(new Color(0, 102, 204));
            boton.setForeground(Color.WHITE);
            boton.setFont(new Font("Arial", Font.BOLD, 12));
            boton.setPreferredSize(new Dimension(120, 30));

            switch (texto) {
                case "Agendar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaAgendarCita(); }); break;
                case "Cancelar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaCancelarCita(); }); break;
                case "Reasignar Cita": boton.addActionListener(e -> { frame.dispose(); crearVentanaReasignarCita(); }); break;
                case "Mis Citas": boton.addActionListener(e -> {}); break;
            }

            panelBotonesNav.add(boton);
        }

        panelInferior.add(panelBotonesNav, BorderLayout.NORTH);

        // Autores
        JPanel panelAutores = new JPanel(new FlowLayout());
        panelAutores.setBackground(Color.WHITE);
        JLabel lblAutores = new JLabel("Antonio Ruiz Pira - Dylan Roa Rodriguez");
        lblAutores.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAutores.setForeground(Color.GRAY);
        panelAutores.add(lblAutores);

        panelInferior.add(panelAutores, BorderLayout.CENTER);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        frame.add(panelPrincipal);
        frame.setVisible(true);
    }
}

