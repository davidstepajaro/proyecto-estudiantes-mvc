package controlador;

import modelo.Estudiante;
import modelo.RegistroEstudiantes;
import vista.IVista;
import vista.Vista;
import java.util.ArrayList;

public class Controlador {

    private RegistroEstudiantes registro;
    private IVista vista;

    public Controlador() {
        this.registro = new RegistroEstudiantes();
        this.vista = new Vista();
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1 -> registrar();
                case 2 -> mostrar();
                case 3 -> filtrar();
                case 4 -> incrementar();
                case 5 -> modificar();
                case 0 -> vista.mostrarMensaje("Fin");
                default -> vista.mostrarMensaje("Invalido");
            }

        } while (opcion != 0);
    }

    private void registrar() {
        int n = vista.leerInt();
        for (int i = 0; i < n; i++) {
            registro.registrarEstudiante(vista.leerEstudiante());
        }
    }

    private void mostrar() {
        vista.mostrarEstudiantes(registro.obtenerOrdenadosPorDefinitiva());
    }

    private void filtrar() {
        double limite = vista.leerDouble();
        vista.mostrarEstudiantes(registro.filtrarPorNota(limite));
    }

    private void incrementar() {
        double inc = vista.leerDouble();
        registro.incrementarNotaDesarrollo(inc);
    }

    private void modificar() {
        String cod = vista.leerString("Codigo: ");
        double nd = vista.leerDouble();
        double nm = vista.leerDouble();
        registro.modificarNotas(cod, nd, nm);
    }
}