package repositorio;

import modelos.Cita;
import modelos.Paciente;
import modelos.Medico;
import dev.vinni.util.UtilArchivos;
import java.util.*;

public class RepositorioCitas {
    private List<Cita> citas;
    private static final String ARCHIVO_CITAS = "citas.txt";
    private List<Medico> medicos;
    private RepositorioPacientes repositorioPacientes; // Nueva referencia

    public RepositorioCitas(List<Medico> medicos, RepositorioPacientes repositorioPacientes) {
        this.citas = new ArrayList<>();
        this.medicos = medicos;
        this.repositorioPacientes = repositorioPacientes;
        cargarCitas();
    }


    public boolean agregarCita(Cita cita) {
        if (validarDisponibilidad(cita)) {
            citas.add(cita);
            guardarCitas();
            return true;
        }
        return false;
    }

    public boolean cancelarCita(Cita cita, String razon) {
        if (citas.contains(cita)) {
            cita.cancelar(razon);
            guardarCitas();
            return true;
        }
        return false;
    }

    public boolean reasignarCita(Cita cita, String nuevaFecha, String nuevaHora) {
        if (validarDisponibilidadReasignacion(cita, nuevaFecha, nuevaHora)) {
            cita.reasignar(nuevaFecha, nuevaHora);
            guardarCitas();
            return true;
        }
        return false;
    }

    public List<Cita> obtenerCitasPorPaciente(Paciente paciente) {
        List<Cita> resultado = new ArrayList<>();
        for (Cita cita : citas) {
            // Verificar que el paciente no sea null antes de comparar
            if (cita.getPaciente() != null &&
                    cita.getPaciente().equals(paciente) &&
                    cita.isActiva()) {
                resultado.add(cita);
            }
        }
        return resultado;
    }

    public List<Cita> obtenerTodas() {
        return new ArrayList<>(citas);
    }



    private boolean validarDisponibilidad(Cita nuevaCita) {
        for (Cita citaExistente : citas) {
            // Verificar null antes de usar equals
            if (citaExistente.isActiva() &&
                    citaExistente.getPaciente() != null &&
                    nuevaCita.getPaciente() != null &&
                    citaExistente.getPaciente().equals(nuevaCita.getPaciente()) &&
                    citaExistente.getFecha().equals(nuevaCita.getFecha()) &&
                    citaExistente.getHoraInicio().equals(nuevaCita.getHoraInicio())) {
                return false;
            }

            if (citaExistente.isActiva() &&
                    citaExistente.getMedico().equals(nuevaCita.getMedico()) &&
                    citaExistente.getFecha().equals(nuevaCita.getFecha()) &&
                    citaExistente.getHoraInicio().equals(nuevaCita.getHoraInicio())) {
                return false;
            }
        }
        return true;
    }

    private boolean validarDisponibilidadReasignacion(Cita cita, String nuevaFecha, String nuevaHora) {
        for (Cita citaExistente : citas) {
            if (citaExistente != cita && citaExistente.isActiva() &&
                    citaExistente.getMedico().equals(cita.getMedico()) &&
                    citaExistente.getFecha().equals(nuevaFecha) &&
                    citaExistente.getHoraInicio().equals(nuevaHora)) {
                return false;
            }
        }
        return true;
    }



    private void cargarCitas() {
        try {
            String[] lineasArray = UtilArchivos.leer(ARCHIVO_CITAS);

            for (String linea : lineasArray) {
                if (linea != null && !linea.trim().isEmpty()) {
                    String[] partes = linea.split("\\|");
                    if (partes.length >= 6) {
                        String idPaciente = partes[0];
                        String nombreMedico = partes[1];
                        String nombreEspecialidad = partes[2];
                        String fecha = partes[3];
                        String horaInicio = partes[4];
                        boolean activa = Boolean.parseBoolean(partes[5]);

                        // Buscar médico
                        Medico medico = buscarMedico(nombreMedico, nombreEspecialidad);
                        if (medico == null) continue;

                        // Buscar paciente por ID - ¡ESTO ES LO QUE FALTABA!
                        Paciente paciente = repositorioPacientes.buscarPorId(idPaciente);
                        if (paciente == null) continue; // Si no existe el paciente, saltar esta cita

                        // Crear cita CON el paciente correcto
                        Cita cita = new Cita(paciente, medico, fecha, horaInicio);
                        if (!activa) {
                            String razon = partes.length > 6 ? partes[6] : "Sin razón";
                            cita.cancelar(razon);
                        }
                        citas.add(cita);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("No se pudieron cargar citas: " + e.getMessage());
        }
    }

    private void guardarCitas() {
        try {
            List<String> lineas = new ArrayList<>();
            for (Cita cita : citas) {
                // Verificar que el paciente no sea null antes de guardar
                if (cita.getPaciente() != null) {
                    String linea = String.join("|",
                            cita.getPaciente().getNumeroIdentificacion(), // Guardar ID del paciente
                            cita.getMedico().getNombre(),
                            cita.getMedico().getEspecialidad().getNombre(),
                            cita.getFecha(),
                            cita.getHoraInicio(),
                            String.valueOf(cita.isActiva()),
                            cita.isActiva() ? "Activa" : "Cancelada"
                    );
                    lineas.add(linea);
                }
            }

            // Convertir a array y guardar
            String[] lineasArray = lineas.toArray(new String[0]);
            UtilArchivos.guardar(ARCHIVO_CITAS, lineasArray, false);

        } catch (Exception e) {
            System.err.println("Error al guardar citas: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private Medico buscarMedico(String nombre, String especialidad) {
        for (Medico medico : medicos) {
            if (medico.getNombre().equals(nombre) &&
                    medico.getEspecialidad().getNombre().equals(especialidad)) {
                return medico;
            }
        }
        return null;
    }

    public void guardarAlSalir() {
        guardarCitas();
    }
}