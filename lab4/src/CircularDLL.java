/**
 * CECS 281 - Data Structures | Lab: Doubly and Circular Linked Lists
 * STUDENT STARTER FILE - complete every method marked TODO.
 *
 * A circular doubly linked list. There is NO null anywhere in a non-empty list:
 *      tail.next == head      and      head.prev == tail
 * Only 'head' is stored - the tail is always head.prev.
 */
public class CircularDLL {

    private DNode head = null;
    private int size = 0;

    public DNode getHead()   { return head; }
    public int size()        { return size; }
    public boolean isEmpty() { return head == null; }

    // =====================================================================
    //  GIVEN METHODS (already implemented)
    // =====================================================================

    /**
     * Adds a node at the END (worked example). O(1) because the tail is head.prev.
     * Notice the special case: in a ONE-node circular list the node points to ITSELF both ways.
     */
    public void append(int data) {
        DNode newNode = new DNode(data);
        if (head == null) {
            newNode.next = newNode;          // points to itself
            newNode.prev = newNode;
            head = newNode;
        } else {
            DNode last = head.prev;          // the tail
            last.next = newNode;             // old tail -> new node
            newNode.prev = last;             // new node <- old tail
            newNode.next = head;             // new node -> head   (wrap around)
            head.prev = newNode;             // head <- new node   (wrap around)
        }
        size++;
    }

    /** Data from head, going forward once around the circle (used by the tester). */
    public String asText() {
        if (head == null) return "";
        StringBuilder sb = new StringBuilder();
        DNode temp = head;
        int guard = 0;
        do {
            if (sb.length() > 0) sb.append(' ');
            sb.append(temp.data);
            temp = temp.next;
        } while (temp != head && guard++ < 1000);
        return sb.toString();
    }

    /** Data from the tail, going backward once around the circle (used by the tester). */
    public String asTextBackward() {
        if (head == null) return "";
        StringBuilder sb = new StringBuilder();
        DNode tail = head.prev;
        DNode temp = tail;
        int guard = 0;
        do {
            if (sb.length() > 0) sb.append(' ');
            sb.append(temp.data);
            temp = temp.prev;
        } while (temp != tail && guard++ < 1000);
        return sb.toString();
    }

    // =====================================================================
    //  PART C - CIRCULAR LIST OPERATIONS
    // =====================================================================

    /** C1: print  CDLL Forward: 10 20 30 40   or   CDLL is empty.
     *  Go around ONCE and stop. A circular list never reaches null, so 'while (temp != null)' would loop forever!
     *  Hint: use do { ... } while (temp != head); */
    // =====================================================================
    //  PART C - CIRCULAR LIST OPERATIONS
    // =====================================================================

    /** C1: print  CDLL Forward: 10 20 30 40   or   CDLL is empty. */
    public void displayForward() {
        if (head == null) {
            System.out.println("CDLL is empty");
            return;
        }

        System.out.print("CDLL Forward: ");
        DNode temp = head;
        do {
            System.out.print(temp.data);
            temp = temp.next;
            if (temp != head) {
                System.out.print(" ");
            }
        } while (temp != head);
        System.out.println();
    }

    /** C2: number of nodes, counted by going once around the circle */
    public int length() {
        if (head == null) {
            return 0;
        }

        int count = 0;
        DNode temp = head;
        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        return count;
    }
    }
