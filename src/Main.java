/**
 * Menú en consola para simular un editor simple con Undo/Redo usando dos pilas.
 * Opciones: 1) Escribir  2) Deshacer  3) Rehacer  4) Peek  5) Salir.
 * Autor: <jorge daniel londono duque> - <estructura de datos>
 */

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        MiPila<String> undo = new MiPila<>();
        MiPila<String> redo = new MiPila<>();
        undo.push("");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            switch (opcion) {
                case 1 -> escribirTexto(undo, redo);
                case 2 -> deshacer(undo, redo);
                case 3 -> rehacer(undo, redo);
                case 4 -> mostrarActual(undo);
                case 5 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== MENÚ =====");
        System.out.println("1. Escribir texto");
        System.out.println("2. Deshacer");
        System.out.println("3. Rehacer");
        System.out.println("4. Mostrar texto actual (peek)");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    private static int leerOpcion() {
        while (!sc.hasNextInt()) { System.out.println("Ingresa 1-5."); sc.next(); System.out.print("Elige una opción: "); }
        return sc.nextInt();
    }

    private static void escribirTexto(MiPila<String> undo, MiPila<String> redo) {
        System.out.print("Escribe el nuevo texto: ");
        sc.nextLine();
        String nuevo = sc.nextLine();
        undo.push(nuevo);
        redo.clear();
        System.out.println("OK. Texto actualizado.");
    }

    private static void deshacer(MiPila<String> undo, MiPila<String> redo) {
        if (undo.size() <= 1) { System.out.println("No hay más para deshacer."); return; }
        String actual = undo.pop();
        redo.push(actual);
        System.out.println("Deshecho. Texto actual: '" + undo.peek() + "'");
    }

    private static void rehacer(MiPila<String> undo, MiPila<String> redo) {
        if (redo.isEmpty()) { System.out.println("No hay para rehacer."); return; }
        String siguiente = redo.pop();
        undo.push(siguiente);
        System.out.println("Rehecho. Texto actual: '" + undo.peek() + "'");
    }

    private static void mostrarActual(MiPila<String> undo) {
        System.out.println("Texto actual (peek): '" + undo.peek() + "'");
    }
}
