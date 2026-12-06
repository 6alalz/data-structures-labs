/**
 * Part C: circular array queue (same fields as QueueUsingCircularArray
 * in the lecture slides). front and rear are -1 when the queue is empty.
 */
/**
 * Part C: circular array queue (same fields as QueueUsingCircularArray
 * in the lecture slides). front and rear are -1 when the queue is empty.
 */
public class CircularQueue {

    int[] elementsArray;
    int front;
    int rear;

    public CircularQueue(int size) {
        elementsArray = new int[size];
        front = -1;
        rear = -1;
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public boolean isFull() {
        return front == (rear + 1) % elementsArray.length;
    }

    // C1
    public void enqueue(int e) {
        if (isFull()) {
            throw new RuntimeException("Queue is full");
        }
        if (front == -1) {
            front = 0;
        }
        rear = (rear + 1) % elementsArray.length;
        elementsArray[rear] = e;
    }

    // C2
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        int value = elementsArray[front];
        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % elementsArray.length;
        }
        return value;
    }

    // C3
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return elementsArray[front];
    }

    // C4
    public int size() {
        if (isEmpty()) {
            return 0;
        }
        int n = elementsArray.length;
        return (rear - front + n) % n + 1;
    }

    // C5
    public void clear() {
        while (!isEmpty()) {
            dequeue();
        }
    }

    public void display() {
        System.out.print("Front -> ");
        if (!isEmpty()) {
            int i = front;
            while (true) {
                System.out.print(elementsArray[i] + " ");
                if (i == rear) {
                    break;
                }
                i = (i + 1) % elementsArray.length;
            }
        }
        System.out.println("<- Rear   (front = " + front + ", rear = " + rear + ")");
    }
}