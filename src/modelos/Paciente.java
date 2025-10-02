package modelos;

public class Paciente extends Usuario {
    private static final long serialVersionUID = 1L;

    private String fechaNacimiento;
    private String telefono;

    public Paciente(String numeroIdentificacion, String contraseña, String nombre,
                    String apellido, String fechaNacimiento, String email, String telefono) {
        super(numeroIdentificacion, contraseña, nombre, apellido, email);
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public String getTelefono() { return telefono; }
}