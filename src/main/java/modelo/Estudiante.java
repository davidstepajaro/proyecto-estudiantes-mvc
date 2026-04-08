package modelo;

public abstract class Estudiante {

    protected String codigo;
    protected String nombre;
    protected double notaDesarrollo;
    protected double notaMatematica;

    public Estudiante(String codigo, String nombre, double notaDesarrollo, double notaMatematica) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notaDesarrollo = notaDesarrollo;
        this.notaMatematica = notaMatematica;
    }

    // POLIMORFISMO
    public abstract double calcularNotaDefinitiva();

    // SOBRECARGA
    public double calcularNotaDefinitiva(double pesoDesarrollo, double pesoMatematica) {
        return (notaDesarrollo * pesoDesarrollo) + (notaMatematica * pesoMatematica);
    }

    public boolean aprueba() {
        return calcularNotaDefinitiva() >= 3.5;
    }

    public void incrementarNotaDesarrollo(double incremento) {
        if (notaDesarrollo + incremento > 5.0) {
            notaDesarrollo = 5.0;
        } else {
            notaDesarrollo += incremento;
        }
    }

    public String getTipo() {
        return this.getClass().getSimpleName();
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getNotaDesarrollo() { return notaDesarrollo; }
    public double getNotaMatematica() { return notaMatematica; }

    // Setters
    public void setNotaDesarrollo(double notaDesarrollo) {
        this.notaDesarrollo = notaDesarrollo;
    }

    public void setNotaMatematica(double notaMatematica) {
        this.notaMatematica = notaMatematica;
    }
}