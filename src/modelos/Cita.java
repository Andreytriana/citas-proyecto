package modelos;

import java.io.Serializable;

public class Cita implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int contadorId = 1;

    private int id;
    private Paciente paciente;
    private Medico medico;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private boolean activa;
    private String razonCancelacion;

    public Cita(Paciente paciente, Medico medico, String fecha, String horaInicio) {
        this.id = contadorId++;
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = calcularHoraFin(horaInicio);
        this.activa = true;
    }

    private String calcularHoraFin(String horaInicio) {
        try {
            String[] partes = horaInicio.split(":");
            int horas = Integer.parseInt(partes[0]);
            int minutos = Integer.parseInt(partes[1]);

            minutos += 40;
            if (minutos >= 60) {
                horas += minutos / 60;
                minutos = minutos % 60;
            }

            return String.format("%02d:%02d", horas, minutos);
        } catch (Exception e) {
            return "08:40";
        }
    }

    // Getters
    public int getId() { return id; }
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
    public String getFecha() { return fecha; }
    public String getHoraInicio() { return horaInicio; }
    public String getHoraFin() { return horaFin; }
    public boolean isActiva() { return activa; }

    public void cancelar(String razon) {
        this.activa = false;
        this.razonCancelacion = razon;
    }

    public void reasignar(String nuevaFecha, String nuevaHora) {
        this.fecha = nuevaFecha;
        this.horaInicio = nuevaHora;
        this.horaFin = calcularHoraFin(nuevaHora);
    }

    public String getInfoCita() {
        return String.format("Cita #%d - Dr. %s - %s - %s - %s",
                id, medico.getNombre(), medico.getEspecialidad().getNombre(),
                fecha, horaInicio);
    }
}