package modelo;

import java.util.Date;

public class Matricula {

    private Date fecha;
    private double notaFinal;

    public Matricula() {
    }

    public Matricula(Date fecha, double notaFinal) {
        this.fecha = fecha;
        this.notaFinal = notaFinal;
    }

    public double calcularNotaFinal() {
        return notaFinal;
    }
}
