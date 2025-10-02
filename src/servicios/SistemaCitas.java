package servicios;

import modelos.*;
import repositorio.*;
import javax.swing.*;
import java.util.*;

public class SistemaCitas {
    private RepositorioPacientes repositorioPacientes;
    private RepositorioCitas repositorioCitas;
    private List<Medico> medicos;
    private List<Especialidad> especialidades;

    public SistemaCitas() {
        // Inicializar datos fijos primero
        inicializarDatosFijos();

        // Luego inicializar repositorios - IMPORTANTE: pasar repositorioPacientes
        this.repositorioPacientes = new RepositorioPacientes();
        this.repositorioCitas = new RepositorioCitas(medicos, repositorioPacientes);
    }



    private void inicializarDatosFijos() {
        this.especialidades = new ArrayList<>();
        this.medicos = new ArrayList<>();

        // Especialidades
        especialidades.add(new Especialidad("Cardiología"));
        especialidades.add(new Especialidad("Dermatología"));
        especialidades.add(new Especialidad("Pediatría"));
        especialidades.add(new Especialidad("Ortopedia"));
        especialidades.add(new Especialidad("Ginecología"));

        // Médicos
        medicos.add(new Medico("Antonio Ruiz Pira", especialidades.get(0)));
        medicos.add(new Medico("Dylan Roa Rodriguez", especialidades.get(1)));
        medicos.add(new Medico("Maria Gonzalez", especialidades.get(2)));
        medicos.add(new Medico("Carlos Lopez", especialidades.get(3)));
        medicos.add(new Medico("Ana Martinez", especialidades.get(4)));
    }

    // gestion paciente

    public boolean autenticarPaciente(String id, String contraseña) {
        return repositorioPacientes.autenticar(id, contraseña);
    }

    public Paciente buscarPaciente(String id) {
        return repositorioPacientes.buscarPorId(id);
    }

    public void agregarPaciente(Paciente paciente) {
        repositorioPacientes.agregarPaciente(paciente);
        JOptionPane.showMessageDialog(null,
                "Paciente registrado exitosamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }



    public boolean agendarCita(Cita nuevaCita) {
        // Validar horario
        if (!validarHoraCita(nuevaCita.getHoraInicio())) {
            JOptionPane.showMessageDialog(null,
                    "Las citas solo pueden agendarse desde las 7:00 AM",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        boolean resultado = repositorioCitas.agregarCita(nuevaCita);
        if (resultado) {
            enviarEmailConfirmacion(nuevaCita.getPaciente(), nuevaCita);
        }
        return resultado;
    }

    public boolean cancelarCita(Cita cita, String razon) {
        boolean resultado = repositorioCitas.cancelarCita(cita, razon);
        if (resultado) {
            JOptionPane.showMessageDialog(null,
                    "Cita cancelada exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultado;
    }

    public boolean reasignarCita(Cita cita, String nuevaFecha, String nuevaHora) {
        // Validar horario
        if (!validarHoraCita(nuevaHora)) {
            JOptionPane.showMessageDialog(null,
                    "Las citas solo pueden reasignarse desde las 7:00 AM",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        boolean resultado = repositorioCitas.reasignarCita(cita, nuevaFecha, nuevaHora);
        if (resultado) {
            JOptionPane.showMessageDialog(null,
                    "Cita reasignada exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultado;
    }

    public List<Cita> getCitasPorPaciente(Paciente paciente) {
        // Validación adicional por si acaso
        if (paciente == null) {
            return new ArrayList<>();
        }
        return repositorioCitas.obtenerCitasPorPaciente(paciente);
    }

    //consultas

    public List<Especialidad> getEspecialidades() {
        return new ArrayList<>(especialidades);
    }

    public List<Medico> getMedicos() {
        return new ArrayList<>(medicos);
    }

    public List<Medico> getMedicosPorEspecialidad(Especialidad especialidad) {
        List<Medico> resultado = new ArrayList<>();
        for (Medico medico : medicos) {
            if (medico.getEspecialidad().equals(especialidad)) {
                resultado.add(medico);
            }
        }
        return resultado;
    }

    // valida

    private boolean validarHoraCita(String hora) {
        try {
            String[] partes = hora.split(":");
            int horas = Integer.parseInt(partes[0]);
            int minutos = Integer.parseInt(partes[1]);

            if (horas < 7) return false;
            if (horas < 0 || horas > 23 || minutos < 0 || minutos > 59) return false;

            return true;
        } catch (Exception e) {
            return false;
        }
    }



    public void enviarEmailConfirmacion(Paciente paciente, Cita cita) {
        String mensaje = String.format(
                "=== EMAIL DE CONFIRMACIÓN ===\n" +
                        "Para: %s\n" +
                        "Asunto: Confirmación de Cita Médica\n\n" +
                        "Estimado(a) %s %s,\n\n" +
                        "Su cita ha sido agendada exitosamente:\n" +
                        "Médico: Dr. %s\n" +
                        "Especialidad: %s\n" +
                        "Fecha: %s\n" +
                        "Hora: %s\n" +
                        "Duración: 40 minutos\n\n" +
                        "Gracias por confiar en Salud Total EPS",
                paciente.getEmail(), paciente.getNombre(), paciente.getApellido(),
                cita.getMedico().getNombre(), cita.getMedico().getEspecialidad().getNombre(),
                cita.getFecha(), cita.getHoraInicio()
        );

        JOptionPane.showMessageDialog(null, mensaje, "Email de Confirmación", JOptionPane.INFORMATION_MESSAGE);
    }



    public void guardarAlSalir() {
        repositorioPacientes.guardarAlSalir();
        repositorioCitas.guardarAlSalir();
        JOptionPane.showMessageDialog(null,
                "Todos los datos han sido guardados",
                "Información", JOptionPane.INFORMATION_MESSAGE);
    }



    public boolean existePaciente(String id) {
        return repositorioPacientes.buscarPorId(id) != null;
    }

    public List<Cita> getTodasLasCitas() {
        return repositorioCitas.obtenerTodas();
    }



    public boolean validarDatosRegistro(String id, String password, String nombre,
                                        String apellido, String fechaNacimiento,
                                        String email, String telefono) {
        if (id == null || id.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El ID es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (password == null || password.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La contraseña es obligatoria", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (apellido == null || apellido.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El apellido es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (existePaciente(id)) {
            JOptionPane.showMessageDialog(null, "Ya existe un paciente con este ID", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    //

    public Paciente crearPaciente(String id, String password, String nombre,
                                  String apellido, String fechaNacimiento,
                                  String email, String telefono) {
        return new Paciente(id, password, nombre, apellido, fechaNacimiento, email, telefono);
    }

    public Cita crearCita(Paciente paciente, Medico medico, String fecha, String hora) {
        return new Cita(paciente, medico, fecha, hora);
    }
}