package modelo;

import java.util.List;

public class Universidad {

    private String nombre;
    private List<Departamento> departamentos;

    public Universidad() {
    }

    public Universidad(String nombre) {
        this.nombre = nombre;
    }
}