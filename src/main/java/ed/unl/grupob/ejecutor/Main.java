package ed.unl.grupob.ejecutor;

import ed.unl.grupob.nodos.TreeNode;
import ed.unl.grupob.loader.TreeLoader;
import ed.unl.grupob.Recorridos.TreeTranversals;
import ed.unl.grupob.util.TreePrinter; // Asegúrate de importar la nueva clase

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        String archivoPorDefecto = "arbol_nodos_generado.txt";

        do {
            limpiarConsolaSimulado();
            System.out.println("   VISUALIZADOR DE ÁRBOLES BINARIOS ");
            System.out.println("1. Cargar archivo preestablecido   ");
            System.out.println("   (" + archivoPorDefecto + ")      ");
            System.out.println("2. Cargar otro archivo (escribir nombre)");
            System.out.println("3. Salir                             ");
            System.out.print("Ingrese una opción: ");

            try {
                String input = sc.nextLine();
                // Evitar error si el usuario da Enter vacío
                if(input.isEmpty()) continue;
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese un número válido.");
                esperarEnter(sc);
                continue;
            }

            switch (opcion) {
                case 1:
                    procesarArbol(Path.of(archivoPorDefecto));
                    esperarEnter(sc);
                    break;
                case 2:
                    System.out.print("Ingrese la ruta o nombre del archivo (ej. mios/arbol.txt): ");
                    String rutaManual = sc.nextLine();
                    procesarArbol(Path.of(rutaManual));
                    esperarEnter(sc);
                    break;
                case 10:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no reconocida.");
                    esperarEnter(sc);
            }

        } while (opcion != 10);

        sc.close();
    }

    private static void procesarArbol(Path file) {
        System.out.println("\nCargando archivo: " + file.toString() + "...");

        try {
            // 1. Cargar
            TreeLoader loader = new TreeLoader();
            TreeNode root = loader.loadFromTxt(file);

            // 2. Imprimir Visualmente (El árbol "como tal")
            TreePrinter visualizer = new TreePrinter();
            visualizer.print(root);

            // 3. Imprimir Recorridos
            TreeTranversals t = new TreeTranversals();

            System.out.println("---BIEVENIDO---");
            System.out.println("    RECORRIDOS    ");
            printList("Preorden", t.preOrder(root));
            printList("Inorden", t.inOrder(root));
            printList("Postorden", t.postOrder(root));
            printList("Por niveles", t.levelOrder(root));
            System.out.println("-----------------------------------------------------------------------------------");

        } catch (Exception e) {
            System.err.println("Error al procesar el arbol:");
            System.err.println("   " + e.getMessage());
            // e.printStackTrace(); // Descomentar si quieres ver el error técnico completo
        }
    }

    private static void printList(String title, List<Integer> list) {
        System.out.printf("%-12s: ", title); // Formato alineado
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i < list.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    private static void esperarEnter(Scanner sc) {
        System.out.println("\nPresione [ENTER] para continuar...");
        sc.nextLine();
    }

    private static void limpiarConsolaSimulado() {
        // Simula limpieza imprimiendo líneas vacías
        for (int i = 0; i < 2; i++) System.out.println();
    }
}