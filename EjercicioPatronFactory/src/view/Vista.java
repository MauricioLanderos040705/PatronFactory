package view;

import java.util.Scanner;

public class Vista {

    private Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n1. Agregar persona");
        System.out.println("2. Mostrar personas");
        System.out.println("3. Salir");
        System.out.print("Opción: ");
        return sc.nextInt();
    }

    public String pedirNombre() {
        sc.nextLine(); // limpiar buffer
        System.out.print("Nombre: ");
        return sc.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}