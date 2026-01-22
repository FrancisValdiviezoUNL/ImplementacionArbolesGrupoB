package ed.unl.grupob.util;

import ed.unl.grupob.nodos.TreeNode;

public class TreePrinter {

    public void print(TreeNode root) {
        if (root == null) {
            System.out.println("(Árbol vacío)");
            return;
        }
        System.out.println("\n    VISTA GRAFICA DE ARBOL    ");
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

        printRecursive(node.getRight(), prefix + (isRight ? "    " : "│   "), true);

        String connector = isRight ? "┌── " : "└── ";

        if (prefix.isEmpty()) connector = "--> ";

        System.out.println(prefix + connector + node.getValue());

        printRecursive(node.getLeft(), prefix + (isRight ? "│   " : "    "), false);
    }
}