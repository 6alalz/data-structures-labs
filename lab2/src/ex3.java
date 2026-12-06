public class ex3 {

    public static long countPairs(int sizeA, int sizeB) {
        long count = 0;
        for (int i = 0; i < sizeA; i++) {
            for (int j = 0; j < sizeB; j++) {
                count = count + 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] pairSizes = {
                {1000, 1000},
                {10000, 1000},
                {10, 10000},
                {10000, 10000}
        };

        System.out.printf("%-10s %-10s %-15s%n", "sizeA", "sizeB", "time (ms)");
        for (int[] p : pairSizes) {
            int a = p[0], b = p[1];
            long start = System.nanoTime();
            countPairs(a, b);
            long end = System.nanoTime();
            double t = (end - start) / 1_000_000.0;
            System.out.printf("%-10d %-10d %-15.4f%n", a, b, t);
        }
    }
}