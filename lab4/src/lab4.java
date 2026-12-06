/**
 * CECS 281 - Data Structures | Lab: Doubly and Circular Linked Lists
 * PART A: Build a doubly linked list by hand (only DNode objects and references).
 */
public class lab4 {
    public static void main(String[] args) {

        // A1. Build   null <- [10] <=> [20] <=> [30] -> null
        DNode n1 = new DNode(10);
        DNode n2 = new DNode(20);
        DNode n3 = new DNode(30);

        n1.next = n2;
        n2.prev = n1;

        n2.next = n3;
        n3.prev = n2;

        DNode head = n1;
        DNode tail = n3;

        // A2. Traverse FORWARD
        DNode tempFwd = head;
        while (tempFwd != null) {
            System.out.print(tempFwd.data + " ");
            tempFwd = tempFwd.next;
        }
        System.out.println();

        // A3. Traverse BACKWARD
        DNode tempBack = tail;
        while (tempBack != null) {
            System.out.print(tempBack.data + " ");
            tempBack = tempBack.prev;
        }
        System.out.println();
    }
}