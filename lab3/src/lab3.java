public class lab3 {

    public static void main(String[] args) {

        // A1. Create the list  head -> 10 -> 20 -> 50 -> null  using ONLY Node objects.
        //     (create the first node, then use .next to attach the others)
        Node head = new Node(10);// A1: build the list
        head.next = new Node(20);
        head.next.next = new Node(50);

// A2: walk the list and print it
        Node temp = head;
        while (temp != null) { System.out.print(temp.data + " "); temp = temp.next; }
        System.out.println();                      // 10 20 50

// A3: add 10 to every value, then print again
        temp = head;
        while (temp != null) { temp.data += 10; temp = temp.next; }
        temp = head;
        while (temp != null) { System.out.print(temp.data + " "); temp = temp.next; }
        System.out.println();                      // 20 30 60
    }
}