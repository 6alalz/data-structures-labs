/**
 * Part B: array queue, brute-force version.
 * The front is always at index 0, so every dequeue shifts the remaining
 * elements one place to the left.
 */
/**
 * Part B: array queue, brute-force version.
 * The front is always at index 0, so every dequeue shifts the remaining
 * elements one place to the left.
 */
public class ShiftArrayQueue {

    int[] data;
    int rear;       // index of the last element, -1 when the queue is empty
    int capacity;

    public ShiftArrayQueue(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.rear = -1;
    }

    // B1
    public boolean isEmpty() {
        return rear == -1;
    }

    // B2
    public boolean isFull() {
        return rear == capacity - 1;
    }

    // B3
    public void enqueue(int x) {
        if (isFull()) {
            throw new RuntimeException("Queue is full");
        }
        rear++;
        data[rear] = x;
    }

    // B4
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        int value = data[0];
        for (int i = 0; i < rear; i++) {
            data[i] = data[i + 1];
        }
        rear--;
        return value;
    }

    // B5
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return data[0];
    }

    // B6
    public int size() {
        return rear + 1;
    }

    public void display() {
        System.out.print("Front -> ");
        for (int i = 0; i < rear; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println("<- Rear");
    }
}