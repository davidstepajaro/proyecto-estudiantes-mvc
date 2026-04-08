package vista;

import modelo.Estudiante;
import java.util.ArrayList;

public interface IVista {

    int mostrarMenu();

    Estudiante leerEstudiante();

    void mostrarEstudiantes(ArrayList<Estudiante> lista);

    double leerDouble();

    int leerInt();

    String leerString(String mensaje);

    void mostrarMensaje(String msg);
}