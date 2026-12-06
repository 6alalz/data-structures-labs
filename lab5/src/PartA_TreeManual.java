
public class PartA_TreeManual {
    public static void main(String[] args) {
        TNode root = new TNode(8);
        TNode n3 = new TNode(3);
        TNode n10 = new TNode(10);
        TNode n1 = new TNode(1);
        TNode n6 = new TNode(6);
        TNode n4 = new TNode(4);
        TNode n7 = new TNode(7);
        TNode n14 = new TNode(14);
        TNode n13 = new TNode(13);

        root.left = n3;
        root.right = n10;
        n3.left = n1;
        n3.right = n6;
        n6.left = n4;
        n6.right = n7;
        n10.right = n14;
        n14.left = n13;

        System.out.println(root.left.right.left.data);
        System.out.println(root.left.right.right.data);
        System.out.println(root.right.right.left.data);

    }
}
