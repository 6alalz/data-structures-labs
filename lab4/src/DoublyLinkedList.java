/**
 * CECS 281 - Data Structures | Lab: Doubly and Circular Linked Lists
 * STUDENT STARTER FILE
 *
 * A doubly linked list object with head, tail and size.
 * Complete every method marked TODO. Do NOT change method names, parameters or return types.
 * Every add/delete method must keep head, tail, size AND both next/prev links correct.
 */
public class DoublyLinkedList {

    private DNode head = null;   // first node
    private DNode tail = null;   // last node
    private int size = 0;        // number of nodes

    public DNode getHead()   { return head; }
    public DNode getTail()   { return tail; }
    public int size()        { return size; }
    public boolean isEmpty() { return head == null; }

    // =====================================================================
    //  GIVEN METHODS (already implemented - read them carefully)
    // =====================================================================

    /** Prints:  DLL (Forward): 5 10 20 30 */
    public void displayForward() {
        DNode temp = head;
        System.out.print("DLL (Forward): ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    /** Data from head to tail separated by single spaces (used by the self-check tester). */
    public String asText() {
        StringBuilder sb = new StringBuilder();
        DNode temp = head;
        int guard = 0;                                   // stops the tester if your links form a cycle
        while (temp != null && guard++ < 1000) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(temp.data);
            temp = temp.next;
        }
        return sb.toString();
    }

    /** Data from tail to head via the prev references (used by the tester to check your prev links). */
    public String asTextBackward() {
        StringBuilder sb = new StringBuilder();
        DNode temp = tail;
        int guard = 0;
        while (temp != null && guard++ < 1000) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(temp.data);
            temp = temp.prev;
        }
        return sb.toString();
    }

    /** Adds a node at the FRONT (worked example - the 5-step process from the lecture). O(1). */
    public void push(int data) {
        DNode newNode = new DNode(data);   // 1-2) allocate node and put in the data
        newNode.next = head;               // 3) new node's next = old head ...
        newNode.prev = null;               //    ... and its prev = null
        if (head != null) {
            head.prev = newNode;           // 4) old head's prev = new node
        } else {
            tail = newNode;                //    (empty list: the new node is also the tail)
        }
        head = newNode;                    // 5) head = new node
        size++;
    }

    public void displayBackward() {
        System.out.print("DLL (Backward): ");
        DNode temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    /** B1: return the number of nodes, counted by traversing (do not just return size). */
    public int length() {
        int count = 0;
        DNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    /** B2: return the FIRST node whose data equals key (the node itself, not the data), or null. */
    public DNode find(int key) {
        DNode temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }


}
