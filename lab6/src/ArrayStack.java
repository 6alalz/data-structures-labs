/**
 * CSCE 281 Data Structure - Lab 5: Stacks
 * Part B: Array implementation of a stack of integers.
 *
 * The bottom of the stack is at index 0.
 * top is the index of the top element; top == -1 means the stack is empty.
 *
 * Do NOT change method names, parameters or return types.
 */
public class ArrayStack {
    private int[] data;
    private int top;
    private int capacity;

    public ArrayStack(int capacity) {
        this.capacity = capacity;
        data = new int[capacity];
        top = -1;
    }

    // B1
    public boolean isEmpty() {
        return top == -1;
    }

    // B2
    public boolean isFull() {
        return top == capacity - 1;
    }

    // B3
    public void push(int x) {
        if (isFull()) {
            throw new RuntimeException("Stack overflow");
        }
        top++;
        data[top] = x;
    }

    // B4
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow");
        }
        int value = data[top];
        top--;
        return value;
    }

    // B5
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow");
        }
        return data[top];
    }

    // B6
    public int size() {
        return top + 1;
    }

    public void display() {
        System.out.print("Top -> ");
        for (int i = top; i >= 0; i--) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}