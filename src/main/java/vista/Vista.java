package vista;

import modelo.Estudiante;
import modelo.EstudiantePregrado;
import modelo.EstudiantePosgrado;
import java.util.ArrayList;
import java.util.Scanner;

public class Vista implements IVista {

    private Scanner sc = new Scanner(System.in);

    @Override
    public int mostrarMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Registrar estudiantes");
        System.out.println("2. Mostrar estudiantes ordenados");
        System.out.println("3. Filtrar por nota");
        System.out.println("4. Incrementar nota desarrollo");
        System.out.println("5. Modificar notas");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
        return leerInt();
    }

    @Override
    public Estudiante leerEstudiante() {
        System.out.print("Codigo: ");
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

    @Override
    public void mostrarEstudiantes(ArrayList<Estudiante> lista) {
        for (Estudiante e : lista) {
            System.out.printf("%s | %s | %s | %.2f%n",
                e.getCodigo(),
                e.getNombre(),
                e.getTipo(),
                e.calcularNotaDefinitiva()
            );
        }
    }

    @Override
    public double leerDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().replace(",", "."));
            } catch (Exception e) {
                System.out.print("Numero invalido: ");
            }
        }
    }

    @Override
    public int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Numero invalido: ");
            }
        }
    }

    @Override
    public String leerString(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    @Override
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}