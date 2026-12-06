public class ex1 {

    public static long linearWork(int n) {
        long counter = 0;
        for (int i = 0; i < n; i++) {
            counter++;
        }
        return counter;
    }

    public static long quadraticWork(int n) {
        long counter = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                counter++;
            }
        }
        return counter;
    }

    public static long logarithmicWork(int n) {
        long counter = 0;
        while (n > 0) {
            n = n / 2;
            counter++;
        }
        return counter;
    }

    public static void main(String[] args) {
        int[] sizes = {1000, 10000, 50000, 100000};

        System.out.printf("%-10s %-18s %-20s %-20s%n",
                "n", "linearWork (ms)", "quadraticWork (ms)", "logarithmicWork (ms)");

        for (int n : sizes) {
            long start1 = System.nanoTime();
            linearWork(n);
            long end1 = System.nanoTime();
            double linTime = (end1 - start1) / 1_000_000.0;

            long start2 = System.nanoTime();
            quadraticWork(n);
            long end2 = System.nanoTime();
            double quadTime = (end2 - start2) / 1_000_000.0;

            long start3 = System.nanoTime();
            logarithmicWork(n);
            long end3 = System.nanoTime();
            double logTime = (end3 - start3) / 1_000_000.0;

            System.out.printf("%-10d %-18.4f %-20.4f %-20.6f%n", n, linTime, quadTime, logTime);
        }
    }
}