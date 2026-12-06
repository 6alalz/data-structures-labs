import java.util.ArrayDeque;

public class IntBST {
    private TNode root;

    // ================= Part B: Traversals =================

    public String preorder() {
        StringBuilder sb = new StringBuilder();
        preorderRec(root, sb);
        return sb.toString().trim();
    }

    private void preorderRec(TNode node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.data).append(" ");
        preorderRec(node.left, sb);
        preorderRec(node.right, sb);
    }

    public String inorder() {
        StringBuilder sb = new StringBuilder();
        inorderRec(root, sb);
        return sb.toString().trim();
    }

    private void inorderRec(TNode node, StringBuilder sb) {
        if (node == null) return;
        inorderRec(node.left, sb);
        sb.append(node.data).append(" ");
        inorderRec(node.right, sb);
    }

    public String postorder() {
        StringBuilder sb = new StringBuilder();
        postorderRec(root, sb);
        return sb.toString().trim();
    }

    private void postorderRec(TNode node, StringBuilder sb) {
        if (node == null) return;
        postorderRec(node.left, sb);
        postorderRec(node.right, sb);
        sb.append(node.data).append(" ");
    }

    public String levelOrder() {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        ArrayDeque<TNode> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TNode current = queue.poll();
            sb.append(current.data).append(" ");
            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
        return sb.toString().trim();
    }

    // ================= Part C: Recursive properties =================

    public int countNodes() {
        return countNodesRec(root);
    }

    private int countNodesRec(TNode node) {
        if (node == null) {
            return 0;
        }
        return countNodesRec(node.left) + countNodesRec(node.right) + 1;
    }

    public int sum() {
        return sumRec(root);
    }

    private int sumRec(TNode node) {
        if (node == null) return 0;
        return node.data + sumRec(node.left) + sumRec(node.right);
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(TNode node) {
        if (node == null) return -1;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(TNode node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeavesRec(node.left) + countLeavesRec(node.right);
    }

    public int countOneChild() {
        return countOneChildRec(root);
    }

    private int countOneChildRec(TNode node) {
        if (node == null) return 0;
        int count = 0;
        if ((node.left == null && node.right != null) || (node.left != null && node.right == null)) {
            count = 1;
        }
        return count + countOneChildRec(node.left) + countOneChildRec(node.right);
    }

    public String descending() {
        StringBuilder sb = new StringBuilder();
        descendingRec(root, sb);
        return sb.toString().trim();
    }

    private void descendingRec(TNode node, StringBuilder sb) {
        if (node == null) return;
        descendingRec(node.right, sb);
        sb.append(node.data).append(" ");
        descendingRec(node.left, sb);
    }

    // ================= Part D: BST operations =================

    public boolean search(int key) {
        TNode current = root;
        while (current != null) {
            if (key == current.data) return true;
            else if (key < current.data) current = current.left;
            else current = current.right;
        }
        return false;
    }

    public void insert(int value) {
        root = insertRec(root, value);
    }

    private TNode insertRec(TNode node, int value) {
        if (node == null) return new TNode(value);
        if (value < node.data) {
            node.left = insertRec(node.left, value);
        } else if (value > node.data) {
            node.right = insertRec(node.right, value);
        }
        return node;
    }

    public int findMax() {
        if (root == null) throw new RuntimeException("Tree is empty");
        TNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private TNode deleteRec(TNode node, int key) {
        if (node == null) return null;

        if (key < node.data) {
            node.left = deleteRec(node.left, key);
        } else if (key > node.data) {
            node.right = deleteRec(node.right, key);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            TNode maxLeft = node.left;
            while (maxLeft.right != null) {
                maxLeft = maxLeft.right;
            }
            node.data = maxLeft.data;
            node.left = deleteRec(node.left, maxLeft.data);
        }
        return node;
    }

    public static void main(String[] args) {
        IntBST t = new IntBST();
        int[] values = {8, 3, 10, 1, 6, 14, 4, 7, 13};
        for (int v : values) {
            t.insert(v);
        }
        System.out.println("Preorder:  " + t.preorder());
        System.out.println("Inorder:   " + t.inorder());
        System.out.println("Postorder: " + t.postorder());
        System.out.println("Level:     " + t.levelOrder());
    }
}