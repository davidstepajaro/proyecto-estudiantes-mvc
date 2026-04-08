package modelo;

public abstract class Estudiante {

    protected String codigo;
    protected String nombre;
    protected double notaDesarrollo;
    protected double notaMatematica;

    // Constructor
    public Estudiante(String codigo, String nombre, double notaDesarrollo, double notaMatematica) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notaDesarrollo = notaDesarrollo;
        this.notaMatematica = notaMatematica;
    }

    // Metodo abstracto (cada tipo de estudiante lo define)
    public abstract double calcularNotaDefinitiva();

    // Metodo comun (usa polimorfismo internamente)
    public boolean aprueba() {
        return calcularNotaDefinitiva() >= 3.5;
    }

    // Incremento con validacion
    public void incrementarNotaDesarrollo(double incremento) {
        if (notaDesarrollo + incremento > 5.0) {
            notaDesarrollo = 5.0;
        } else {
            notaDesarrollo += incremento;
        }
    }

    // Metodo opcional para mostrar tipo de estudiante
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