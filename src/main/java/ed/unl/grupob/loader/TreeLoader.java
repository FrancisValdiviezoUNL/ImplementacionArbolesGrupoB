package ed.unl.grupob.loader;

import ed.unl.grupob.nodos.TreeNode;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TreeLoader {

    private static class NodeRow {
        final int id;
        final int value;
        final int leftId;
        final int rightId;

        NodeRow(int id, int value, int leftId, int rightId) {
            this.id = id;
            this.value = value;
            this.leftId = leftId;
            this.rightId = rightId;
        }
    }

    public TreeNode loadFromTxt(Path file) {
        List<String> lines = readNonEmptyLines(file);
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("El archivo está vacío.");
        }

        int n = parseIntSafe(lines.get(0), "Primera línea (N) inválida.");
        if (n <= 0) {
            throw new IllegalArgumentException("N debe ser > 0. N=" + n);
        }

        if (lines.size() - 1 < n) {
            throw new IllegalArgumentException("Se esperaban " + n + " nodos, pero hay " + (lines.size() - 1) + " líneas de nodos.");
        }

        TreeNode[] nodes = new TreeNode[n];
        boolean[] isChild = new boolean[n];
        List<NodeRow> rows = new ArrayList<>(n);

        // 1) Leer filas y crear nodos (sin enlazar)
        for (int i = 1; i <= n; i++) {
            String line = lines.get(i);
            String[] parts = line.split(";");
            if (parts.length != 4) {
                throw new IllegalArgumentException("Línea inválida (se esperan 4 campos separados por ';'): " + line);
            }

            int id = parseIntSafe(parts[0], "ID inválido: " + parts[0]);
            int value = parseIntSafe(parts[1], "Valor inválido: " + parts[1]);
            int leftId = parseIntSafe(parts[2], "ID hijo izq inválido: " + parts[2]);
            int rightId = parseIntSafe(parts[3], "ID hijo der inválido: " + parts[3]);

            validateIdRange(id, n, "id");
            validateChildIdRange(leftId, n, "leftId");
            validateChildIdRange(rightId, n, "rightId");

            if (nodes[id] != null) {
                throw new IllegalArgumentException("ID repetido en archivo: " + id);
            }

            nodes[id] = new TreeNode(id, value);
            rows.add(new NodeRow(id, value, leftId, rightId));

            if (leftId != -1) isChild[leftId] = true;
            if (rightId != -1) isChild[rightId] = true;
        }

        // 2) Enlazar referencias (left/right)
        for (NodeRow r : rows) {
            TreeNode current = nodes[r.id];
            current.setLeft(r.leftId == -1 ? null : nodes[r.leftId]);
            current.setRight(r.rightId == -1 ? null : nodes[r.rightId]);
        }

        // 3) Encontrar raíz (el que no es hijo de nadie)
        int rootId = findRootId(isChild);
        if (rootId == -1) {
            throw new IllegalArgumentException("No se pudo detectar la raíz (archivo podría tener ciclos o múltiples raíces).");
        }

        return nodes[rootId];
    }

    private int findRootId(boolean[] isChild) {
        int root = -1;
        for (int i = 0; i < isChild.length; i++) {
            if (!isChild[i]) {
                if (root != -1) {
                    // más de una raíz -> bosque
                    throw new IllegalArgumentException("Hay múltiples raíces detectadas (bosque). Ej: " + root + " y " + i);
                }
                root = i;
            }
        }
        return root;
    }

    private List<String> readNonEmptyLines(Path file) {
        try (BufferedReader br = Files.newBufferedReader(file)) {
            List<String> out = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) out.add(line);
            }
            return out;
        } catch (IOException e) {
            throw new IllegalArgumentException("No se pudo leer el archivo: " + file, e);
        }
    }

    private int parseIntSafe(String raw, String errorMessage) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage, e);
        }
    }

    private void validateIdRange(int id, int n, String field) {
        if (id < 0 || id >= n) {
            throw new IllegalArgumentException("El " + field + " está fuera de rango [0.." + (n - 1) + "]: " + id);
        }
    }

    private void validateChildIdRange(int childId, int n, String field) {
        if (childId != -1 && (childId < 0 || childId >= n)) {
            throw new IllegalArgumentException("El " + field + " está fuera de rango o no es -1: " + childId);
        }
    }
}
