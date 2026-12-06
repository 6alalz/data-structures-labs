/**
 * Part A: build a circular queue by hand, using only an int array
 * and two int variables, front and rear. Do not use any queue class.
 */
public class PartA_QueueManual {

    public static void main(String[] args) {
        int[] q = new int[5];
        int front = -1;
        int rear = -1;
        // A1
        System.out.println("A1:");
        if (front == -1) front = 0;
        rear = (rear + 1) % q.length;
        q[rear] = 10;

        if (front == -1) front = 0;
        rear = (rear + 1) % q.length;
        q[rear] = 20;

        if (front == -1) front = 0;
        rear = (rear + 1) % q.length;
        q[rear] = 30;

        System.out.println("front = " + front + ", rear = " + rear);

        // A2
        System.out.println("A2:");
        int i = front;
        while (true) {
            System.out.print(q[i] + " ");
            if (i == rear) break;
            i = (i + 1) % q.length;
        }
        System.out.println();

        // A3
        System.out.println("A3:");
        int value = q[front];
        front = (front + 1) % q.length;
        System.out.println("Dequeued: " + value);

        value = q[front];
        front = (front + 1) % q.length;
        System.out.println("Dequeued: " + value);

        System.out.print("Remaining: ");
        i = front;
        while (true) {
            System.out.print(q[i] + " ");
            if (i == rear) break;
            i = (i + 1) % q.length;
        }
        System.out.println();

        // A4
        System.out.println("A4:");
        if (front == -1) front = 0;
        rear = (rear + 1) % q.length;
        q[rear] = 40;

        if (front == -1) front = 0;
        rear = (rear + 1) % q.length;
        q[rear] = 50;

        if (front == -1) front = 0;
        rear = (rear + 1) % q.length;
        q[rear] = 60;

        System.out.println("front = " + front + ", rear = " + rear);
        System.out.print("Queue: ");
        i = front;
        while (true) {
            System.out.print(q[i] + " ");
            if (i == rear) break;
            i = (i + 1) % q.length;
        }
        System.out.println();
    }
}
