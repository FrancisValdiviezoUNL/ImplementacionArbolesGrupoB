package ed.unl.grupob.util;

import ed.unl.grupob.nodos.TreeNode;

public class TreePrinter {

    public void print(TreeNode root) {
        if (root == null) {
            System.out.println("(Árbol vacío)");
            return;
        }
        System.out.println("\n    VISTA HORIZONTAL CONECTADA    ");
        // false indica que la raíz no tiene conector inicial, o lo tratamos neutro
        printRecursive(root, "", true);
        System.out.println("-----------------------------------\n");
    }

    /**
     * @param node El nodo a imprimir
     * @param prefix El string que se imprime antes del conector (espacios o líneas verticales)
     * @param isRight Indica si este nodo es un hijo derecho (va arriba) o izquierdo (va abajo)
     */
    private void printRecursive(TreeNode node, String prefix, boolean isRight) {
        if (node == null) return;

        // 1. Imprimir subárbol DERECHO (Arriba)
        // Si venimos de un hijo DERECHO (isRight=true), el prefijo para nuestros hijos
        // debe tener espacios "    ". Si venimos de un hijo IZQUIERDO, necesitamos la barra "│   "
        // para conectar con el nodo de abajo.
        printRecursive(node.getRight(), prefix + (isRight ? "    " : "│   "), true);

        // 2. Imprimir el nodo actual
        // Si es derecho usa "┌──", si es izquierdo usa "└──"
        // Nota: La raíz es un caso especial, pero aquí la trataremos como "└──" visualmente o neutro.
        // Para que la raíz se vea distinta, podemos chequear el prefijo, pero este ternario funciona bien.
        String connector = isRight ? "┌── " : "└── ";

        // Corrección visual para la raíz (si prefijo está vacío, no imprimimos conector curvo)
        if (prefix.isEmpty()) connector = "--> ";

        System.out.println(prefix + connector + node.getValue());

        // 3. Imprimir subárbol IZQUIERDO (Abajo)
        // La lógica del prefijo es inversa a la del hijo derecho.
        printRecursive(node.getLeft(), prefix + (isRight ? "│   " : "    "), false);
    }
}