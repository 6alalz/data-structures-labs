/**
 * CSCE 281 - Lab 6: Priority Queues (Binary Heap)
 * MinHeap - STARTER (complete every method marked TODO)
 *
 * Array implementation of a binary min-heap (lecture, Chapter 9).
 * The root is stored at index 1; index 0 is not used.
 *   left child of i  -> 2i
 *   right child of i -> 2i + 1
 *   parent of i      -> i / 2
 */
public class MinHeap {

    private static final int DEFAULT_CAPACITY = 10;

    private int[] heap;   // heap[1..size] holds the items, heap[0] is unused
    private int size;     // number of items in the heap

    /** Creates an empty heap. */
    public MinHeap() {
        heap = new int[DEFAULT_CAPACITY + 1];
        size = 0;
    }

    /** Creates a heap from the given items using buildHeap (Part D). */
    public MinHeap(int[] items) {
        heap = new int[items.length + 1];
        size = items.length;
        for (int i = 0; i < items.length; i++) {
            heap[i + 1] = items[i];   // copy in the given order (structure property only)
        }
        buildHeap();                  // then restore the heap-order property
    }

    public int size()        { return size; }
    public boolean isEmpty() { return size == 0; }

    /** Returns the items in array order (index 1..size), e.g. "13 21 16 24". Empty heap -> "". */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= size; i++) {
            sb.append(heap[i]).append(' ');
        }
        return sb.toString().trim();
    }

    /**
     * Wraps the given items exactly as they are (no reordering).
     * Used by LabTest_Heap to build test heaps - do not change it.
     */
    static MinHeap fromArray(int... items) {
        MinHeap h = new MinHeap();
        h.heap = new int[items.length + 1];
        for (int i = 0; i < items.length; i++) {
            h.heap[i + 1] = items[i];
        }
        h.size = items.length;
        return h;
    }

    /** Doubles the array when it is full. */
    private void enlargeArray() {
        int[] bigger = new int[heap.length * 2];
        for (int i = 1; i <= size; i++) {
            bigger[i] = heap[i];
        }
        heap = bigger;
    }

    // ===================== Part B =====================

    // B1
    public static int parent(int i) { return i / 2; }
    public static int left(int i)   { return 2 * i; }
    public static int right(int i)  { return 2 * i + 1; }

    // B2
    public int findMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[1];
    }

    // B3
    public void insert(int x) {
        if (size == heap.length - 1) {
            enlargeArray();
        }
        int hole = ++size;
        while (hole > 1 && x < heap[parent(hole)]) {
            heap[hole] = heap[parent(hole)];
            hole = parent(hole);
        }
        heap[hole] = x;
    }
    // ===================== Part C =====================

    // C1
    private void percolateDown(int hole) {
        int tmp = heap[hole];
        int child;
        while (left(hole) <= size) {
            child = left(hole);
            if (child + 1 <= size && heap[child + 1] < heap[child]) {
                child++;
            }
            if (heap[child] < tmp) {
                heap[hole] = heap[child];
                hole = child;
            } else {
                break;
            }
        }
        heap[hole] = tmp;
    }

    // C2
    public int deleteMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        int min = heap[1];
        heap[1] = heap[size--];
        percolateDown(1);
        return min;
    }

    // ===================== Part D =====================

    // D1
    private void buildHeap() {
        for (int i = size / 2; i >= 1; i--) {
            percolateDown(i);
        }
    }

    // D2
    public boolean isMinHeap() {
        for (int i = 2; i <= size; i++) {
            if (heap[i] < heap[parent(i)]) {
                return false;
            }
        }
        return true;
    }

    // D3
    public static String heapSort(int[] items) {
        MinHeap h = new MinHeap(items);
        StringBuilder sb = new StringBuilder();
        while (!h.isEmpty()) {
            sb.append(h.deleteMin()).append(' ');
        }
        return sb.toString().trim();
    }
}
