/**
 * CECS 281 - Data Structures | Lab: Doubly and Circular Linked Lists
 * A node of a doubly linked list: data + a reference in BOTH directions.
 * (Given - do not modify)
 */
public class DNode {
    int data;      // the data part
    DNode next;    // reference to the next node     (null for the last node in a NON-circular list)
    DNode prev;    // reference to the previous node (null for the first node in a NON-circular list)

    DNode(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
