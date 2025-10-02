package modelos;

import java.io.Serializable;

public class Especialidad implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;

    public Especialidad(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Especialidad that = (Especialidad) obj;
        return nombre.equals(that.nombre);
    }
}