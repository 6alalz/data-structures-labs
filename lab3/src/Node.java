/**
 * CECS 281 - Data Structures | Lab: Linked Lists
 * A single node of a singly linked list.
 * (Given - do not modify)
 */
public class Node {
    int data;     // the data part
    Node next;    // the link part: reference to the next node (null for the last node)

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
