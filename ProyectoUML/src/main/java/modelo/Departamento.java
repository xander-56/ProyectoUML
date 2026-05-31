package modelo;

import java.util.List;

public class Departamento {

    private String nombre;
    private List<Curso> cursos;

    public Departamento() {
    }

    public Departamento(String nombre) {
        this.nombre = nombre;
    }
}
