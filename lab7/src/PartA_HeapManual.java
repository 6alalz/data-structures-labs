/**
 * CSCE 281 - Lab 6: Priority Queues (Binary Heap)
 * Part A: work with a heap stored in a plain array - no MinHeap class yet.
 */
public class PartA_HeapManual {

    public static void main(String[] args) {

        // The lecture heap. Index 0 is NOT used, so the root is at index 1.
        //            index:  0   1   2   3   4   5   6   7   8   9  10
        int[] heap =       {  0, 13, 21, 16, 24, 31, 19, 68, 65, 26, 32 };
        int size = 10;

        // A1
        int i = 4;
        System.out.println("node " + heap[i] + "  parent " + heap[i / 2]
                + "  left " + heap[2 * i] + "  right " + heap[2 * i + 1]);

// A2
        for (int j = size; j >= 1; j = j / 2) {
            System.out.print(heap[j] + " ");
        }
        System.out.println();

// A3
        for (int j = 1; j <= size; j++) {
            if (2 * j > size) {
                System.out.print(heap[j] + " ");
            }
        }
        System.out.println();
    }
}
