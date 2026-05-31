package modelo;

public class Estudiante extends Persona {

    private boolean repetidor;

    public Estudiante() {
    }

    public Estudiante(boolean repetidor) {
        this.repetidor = repetidor;
    }

    public Matricula inscribirse(Curso c) {
        return null;
    }
}