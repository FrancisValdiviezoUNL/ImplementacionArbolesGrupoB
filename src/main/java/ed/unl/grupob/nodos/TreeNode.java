package ed.unl.grupob.nodos;

public class TreeNode {
    private final int id;
    private final int value;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(int id, int value) {
        this.id = id;
        this.value = value;
    }

    public int getId() { return id; }
    public int getValue() { return value; }

    public TreeNode getLeft() { return left; }
    public TreeNode getRight() { return right; }

    public void setLeft(TreeNode left) { this.left = left; }
    public void setRight(TreeNode right) { this.right = right; }

    @Override
    public String toString() {
        return "TreeNode{id=" + id + ", value=" + value + "}";
    }
}
