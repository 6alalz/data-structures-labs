public class SinglyLinkedList {

    public Node head = null;   // ONE goal in life: point to the first node
    private int size = 0;      // number of nodes (every add/delete must keep this up to date)

    public int size()        { return size; }
    public boolean isEmpty() { return head == null; }

    /** Prints the list as:  10 -> 20 -> 50 -> null */
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public String asText() {
        StringBuilder sb = new StringBuilder();
        Node temp = head;
        while (temp != null) {
            sb.append(temp.data);
            if (temp.next != null) sb.append(' ');
            temp = temp.next;
        }
        return sb.toString();
    }

    public void addNodeFront(int data) {
        Node newNode = new Node(data);   // 1) create the new node
        newNode.next = head;             // 2) link it to the current first node
        head = newNode;                  // 3) make head point to the new node
        size++;
    }

    // B1: int length()
    public int length() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // B2: int sum()
    public int sum() {
        int total = 0;
        Node temp = head;
        while (temp != null) {
            total += temp.data;
            temp = temp.next;
        }
        return total;
    }

    // B3: boolean search(int key)
    public boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // B4: int max()
    public int max() {
        if (head == null) return 0;

        int max = head.data;
        Node temp = head.next;

        while (temp != null) {
            if (temp.data > max) {
                max = temp.data;
            }
            temp = temp.next;
        }
        return max;
    }
}