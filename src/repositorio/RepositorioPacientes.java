package repositorio;

import modelos.Paciente;
import dev.vinni.util.UtilArchivos;
import java.util.*;

public class RepositorioPacientes {
    private List<Paciente> pacientes;
    private static final String ARCHIVO_PACIENTES = "pacientes.txt";

    public RepositorioPacientes() {
        this.pacientes = new ArrayList<>();
        cargarPacientes();
    }


    public void agregarPaciente(Paciente paciente) {
        pacientes.add(paciente);
        guardarPacientes();
    }

    public Paciente buscarPorId(String id) {
        for (Paciente paciente : pacientes) {
            if (paciente.getNumeroIdentificacion().equals(id)) {
                return paciente;
            }
        }
        return null;
    }

    public boolean autenticar(String id, String contraseña) {
        Paciente paciente = buscarPorId(id);
        return paciente != null && paciente.getContraseña().equals(contraseña);
    }

    public List<Paciente> obtenerTodos() {
        return new ArrayList<>(pacientes);
    }



    private void cargarPacientes() {
        try {
            // Tu librería retorna String[], no List<String>
            String[] lineasArray = UtilArchivos.leer(ARCHIVO_PACIENTES);

            // Convertir array a lista o trabajar directamente con el array
            for (String linea : lineasArray) {
                if (linea != null && !linea.trim().isEmpty()) {
                    String[] partes = linea.split("\\|");
                    if (partes.length == 7) {
                        Paciente paciente = new Paciente(
                                partes[0], // id
                                partes[1], // password
                                partes[2], // nombre
                                partes[3], // apellido
                                partes[4], // fechaNacimiento
                                partes[5], // email
                                partes[6]  // telefono
                        );
                        pacientes.add(paciente);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("No se pudieron cargar pacientes: " + e.getMessage());
            // Archivo no existe, se creará después
        }

        // Si no hay pacientes, crear algunos de prueba
        if (pacientes.isEmpty()) {
            crearPacientesPrueba();
        }
    }

    private void guardarPacientes() {
        try {
            List<String> lineas = new ArrayList<>();
            for (Paciente paciente : pacientes) {
                String linea = String.join("|",
                        paciente.getNumeroIdentificacion(),
                        paciente.getContraseña(),
                        paciente.getNombre(),
                        paciente.getApellido(),
                        paciente.getFechaNacimiento(),
                        paciente.getEmail(),
                        paciente.getTelefono()
                );
                lineas.add(linea);
            }

            // Convertir a array para usar con tu librería
            String[] lineasArray = lineas.toArray(new String[0]);

            // Usar tu librería - asumiendo que el método es guardar(String, String[], boolean)
            UtilArchivos.guardar(ARCHIVO_PACIENTES, lineasArray, false);

        } catch (Exception e) {
            System.err.println("Error al guardar pacientes: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void crearPacientesPrueba() {
        agregarPaciente(new Paciente("123", "pass123", "Juan", "Perez",
                "01/01/1990", "juan@email.com", "3001234567"));
        agregarPaciente(new Paciente("456", "pass456", "Maria", "Gomez",
                "15/05/1985", "maria@email.com", "3109876543"));
    }

    public void guardarAlSalir() {
        guardarPacientes();
    }
}