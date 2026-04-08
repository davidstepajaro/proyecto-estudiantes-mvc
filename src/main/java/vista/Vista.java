package vista;

import modelo.Estudiante;
import modelo.EstudiantePregrado;
import modelo.EstudiantePosgrado;
import java.util.ArrayList;
import java.util.Scanner;

public class Vista implements IVista {

    private Scanner sc = new Scanner(System.in);

    // MENU
    @Override
    public int mostrarMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Registrar estudiantes");
        System.out.println("2. Mostrar todos los estudiantes (ordenados por definitiva)");
        System.out.println("3. Mostrar estudiantes por nota limite");
        System.out.println("4. Incrementar nota de desarrollo");
        System.out.println("5. Modificar notas de un estudiante");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");

        return leerInt();
    }

    // LECTURA DE ESTUDIANTE
    @Override
    public Estudiante leerEstudiante() {

        System.out.print("Codigo (>21000): ");
        String codigo = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Nota Desarrollo: ");
        double nd = leerDouble();

        System.out.print("Nota Matematica: ");
        double nm = leerDouble();

        System.out.print("Tipo (1=Pregrado, 2=Posgrado): ");
        int tipo = leerInt();

        if (tipo == 2) {
            return new EstudiantePosgrado(codigo, nombre, nd, nm);
        } else {
            return new EstudiantePregrado(codigo, nombre, nd, nm);
        }
    }

    // MOSTRAR ESTUDIANTES
    @Override
    public void mostrarEstudiantes(ArrayList<Estudiante> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        for (Estudiante e : lista) {
            System.out.printf(
                "%s | %s | Tipo: %s | Desarrollo: %.2f | Matematicas: %.2f | Definitiva: %.2f | %s%n",
                e.getCodigo(),
                e.getNombre(),
                e.getTipo(),
                e.getNotaDesarrollo(),
                e.getNotaMatematica(),
                e.calcularNotaDefinitiva(),
                e.aprueba() ? "SI APRUEBA" : "NO APRUEBA"
            );
        }
    }

    // LECTURA SEGURA DOUBLE
    @Override
    public double leerDouble() {
        while (true) {
            try {
                String entrada = sc.nextLine().trim();
                entrada = entrada.replace(",", ".");
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Entrada invalida. Use numeros (ej: 4.5 o 4,5): ");
            }
        }
    }

    // LECTURA SEGURA INT
    @Override
    public int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero entero valido: ");
            }
        }
    }

    // LECTURA STRING
    @Override
    public String leerString(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    // MENSAJES
    @Override
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}