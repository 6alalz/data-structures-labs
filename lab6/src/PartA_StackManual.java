/**
 * CSCE 281 Data Structure - Lab 5: Stacks
 * Part A: Build a stack by hand using only SNode objects.
 */
public class PartA_StackManual {
    public static void main(String[] args) {
        SNode top = null;   // empty stack

        // ===== A1: Push 10, then 20, then 30 =====
        SNode n1 = new SNode(10);
        n1.next = top;
        top = n1;

        SNode n2 = new SNode(20);
        n2.next = top;
        top = n2;

        SNode n3 = new SNode(30);
        n3.next = top;
        top = n3;

        // ===== A2: Traverse from top to bottom =====
        SNode temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();

        // ===== A3: Pop twice by hand, then print what remains =====
        int value = top.data;
        top = top.next;
        System.out.println("Popped: " + value);

        value = top.data;
        top = top.next;
        System.out.println("Popped: " + value);

        System.out.print("Remaining: ");
        temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
