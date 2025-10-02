package modelos;

import java.io.Serializable;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String numeroIdentificacion;
    protected String contraseña;
    protected String nombre;
    protected String apellido;
    protected String email;

    public Usuario(String numeroIdentificacion, String contraseña, String nombre,
                   String apellido, String email) {
        this.numeroIdentificacion = numeroIdentificacion;
        this.contraseña = contraseña;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

    // Getters
    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public String getContraseña() { return contraseña; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEmail() { return email; }
}