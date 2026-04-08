package modelo;

public class EstudiantePosgrado extends Estudiante {

    public EstudiantePosgrado(String codigo, String nombre, double notaDesarrollo, double notaMatematica) {
        super(codigo, nombre, notaDesarrollo, notaMatematica);
    }

    @Override
    public double calcularNotaDefinitiva() {
        return (notaDesarrollo * 0.6) + (notaMatematica * 0.4);
    }
}