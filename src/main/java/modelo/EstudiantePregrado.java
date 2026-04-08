package modelo;

public class EstudiantePregrado extends Estudiante {

    public EstudiantePregrado(String codigo, String nombre, double notaDesarrollo, double notaMatematica) {
        super(codigo, nombre, notaDesarrollo, notaMatematica);
    }

    @Override
    public double calcularNotaDefinitiva() {
        return (notaDesarrollo * 0.55) + (notaMatematica * 0.45);
    }
}