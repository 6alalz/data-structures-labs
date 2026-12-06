/**
 * Part D: queue applications. Use your CircularQueue.
 */
/**
 * Part D: queue applications. Use your CircularQueue.
 */
public class QueueApps {

    // D1
    public static String josephus(int n, int k) {
        CircularQueue q = new CircularQueue(n);
        for (int i = 1; i <= n; i++) {
            q.enqueue(i);
        }
        StringBuilder result = new StringBuilder();
        while (!q.isEmpty()) {
            for (int i = 0; i < k - 1; i++) {
                q.enqueue(q.dequeue());
            }
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(q.dequeue());
        }
        return result.toString();
    }

    // D2
    public static void rotate(CircularQueue q, int k) {
        if (q.isEmpty()) {
            return;
        }
        int times = k % q.size();
        for (int i = 0; i < times; i++) {
            q.enqueue(q.dequeue());
        }
    }

    // D3
    public static String binaryNumbers(int n) {
        if (n <= 0) {
            return "";
        }
        CircularQueue q = new CircularQueue(2 * n + 2);
        q.enqueue(1);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int x = q.dequeue();
            if (i > 0) {
                result.append(" ");
            }
            result.append(x);
            q.enqueue(x * 10);
            q.enqueue(x * 10 + 1);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(josephus(7, 3));
        CircularQueue q = new CircularQueue(4);
        q.enqueue(10); q.enqueue(20); q.enqueue(30); q.enqueue(40);
        rotate(q, 1);
        q.display();
        System.out.println(binaryNumbers(5));
    }
}