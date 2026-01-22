package ed.unl.grupob.Recorridos;

import ed.unl.grupob.nodos.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class TreeTranversals {

    public List<Integer> preOrder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        preOrderRec(root, out);
        return out;
    }

    private void preOrderRec(TreeNode node, List<Integer> out) {
        if (node == null) return;
        out.add(node.getValue());
        preOrderRec(node.getLeft(), out);
        preOrderRec(node.getRight(), out);
    }

    public List<Integer> inOrder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        inOrderRec(root, out);
        return out;
    }

    private void inOrderRec(TreeNode node, List<Integer> out) {
        if (node == null) return;
        inOrderRec(node.getLeft(), out);
        out.add(node.getValue());
        inOrderRec(node.getRight(), out);
    }

    public List<Integer> postOrder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        postOrderRec(root, out);
        return out;
    }

    private void postOrderRec(TreeNode node, List<Integer> out) {
        if (node == null) return;
        postOrderRec(node.getLeft(), out);
        postOrderRec(node.getRight(), out);
        out.add(node.getValue());
    }

    public List<Integer> levelOrder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        if (root == null) return out;

        Deque<TreeNode> q = new ArrayDeque<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode cur = q.poll();
            out.add(cur.getValue());

            if (cur.getLeft() != null) q.add(cur.getLeft());
            if (cur.getRight() != null) q.add(cur.getRight());
        }
        return out;
    }

    // Extra útil: si tu profe quiere imprimir IDs en vez de valores
    public List<Integer> preOrderIds(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        preOrderIdsRec(root, out);
        return out;
    }

    private void preOrderIdsRec(TreeNode node, List<Integer> out) {
        if (node == null) return;
        out.add(node.getId());
        preOrderIdsRec(node.getLeft(), out);
        preOrderIdsRec(node.getRight(), out);
    }
}

