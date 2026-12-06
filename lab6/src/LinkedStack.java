/**
 * CSCE 281 Data Structure - Lab 5: Stacks
 * Part C: Linked list implementation of a stack of integers.
 *
 * top refers to the first node; each node points to the node below it.
 * push inserts at the front, pop deletes the front node.
 *
 * Do NOT change method names, parameters or return types.
 */
public class LinkedStack {
    private SNode top;
    private int size;

    public boolean isEmpty() {
        return top == null;
    }

    // C1
    public void push(int x) {
        SNode n = new SNode(x);
        n.next = top;
        top = n;
        size++;
    }

    // C2
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow");
        }
        int value = top.data;
        top = top.next;
        size--;
        return value;
    }

    // C3
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow");
        }
        return top.data;
    }

    // C4
    public int length() {
        int count = 0;
        SNode temp = top;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // C5
    public boolean contains(int key) {
        SNode temp = top;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void display() {
        System.out.print("Top -> ");
        SNode temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}