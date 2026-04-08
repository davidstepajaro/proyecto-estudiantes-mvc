package controlador;

import modelo.Estudiante;
import modelo.RegistroEstudiantes;
import vista.IVista;
import vista.Vista;
import java.util.ArrayList;

public class Controlador {

    private RegistroEstudiantes registro;
    private IVista vista; // POLIMORFISMO CON INTERFAZ

    public Controlador() {
        this.registro = new RegistroEstudiantes();
        this.vista = new Vista(); // Se instancia la implementación
    }

    public void iniciar() {

        int opcion;

        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {

                case 1 -> registrarEstudiantes();

                case 2 -> mostrarOrdenados();

                case 3 -> mostrarPorNotaLimite();

                case 4 -> incrementarNotaDesarrollo();

                case 5 -> modificarNotas();

                case 0 -> vista.mostrarMensaje("Programa finalizado.");

                default -> vista.mostrarMensaje("Opcion invalida.");
            }

        } while (opcion != 0);
    }

    // ================== OPCION 1 ==================
    private void registrarEstudiantes() {
        vista.mostrarMensaje("Numero de estudiantes:");
        int n = vista.leerInt();

        for (int i = 0; i < n; i++) {
            Estudiante e = vista.leerEstudiante();
            registro.registrarEstudiante(e);
        }
    }

    // ================== OPCION 2 ==================
    private void mostrarOrdenados() {
        ArrayList<Estudiante> lista = registro.obtenerOrdenadosPorDefinitiva();
        vista.mostrarEstudiantes(lista);
    }

    // ================== OPCION 3 ==================
    private void mostrarPorNotaLimite() {
        vista.mostrarMensaje("Nota limite:");
        double limite = vista.leerDouble();

        ArrayList<Estudiante> filtrados = registro.filtrarPorNota(limite);
        vista.mostrarEstudiantes(filtrados);
    }

    // ================== OPCION 4 ==================
    private void incrementarNotaDesarrollo() {
        vista.mostrarMensaje("Incremento (0.0 a 0.5):");
        double inc = vista.leerDouble();

        registro.incrementarNotaDesarrollo(inc);
        vista.mostrarMensaje("Notas de desarrollo actualizadas.");
    }

    // ================== OPCION 5 ==================
    private void modificarNotas() {
        String codigo = vista.leerString("Codigo del estudiante:");

        vista.mostrarMensaje("Nueva nota Desarrollo:");
        double nd = vista.leerDouble();

        vista.mostrarMensaje("Nueva nota Matematica:");
        double nm = vista.leerDouble();

        boolean actualizado = registro.modificarNotas(codigo, nd, nm);

        if (actualizado) {
            vista.mostrarMensaje("Notas modificadas correctamente.");
        } else {
            vista.mostrarMensaje("Estudiante no encontrado.");
        }
    }
}