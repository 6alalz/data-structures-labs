public class ex2 {

    public static long quadraticWork(int n) {
        long counter = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                counter++;
            }
        }
        return counter;
    }

    public static void main(String[] args) {
        double c1 = 20.0 / (5 * 5);
        double predicted20 = c1 * 20 * 20;
        System.out.printf("Q1 predicted T(20) = %.2f ms%n", predicted20);

        double c2 = 15.0 / 5.0;
        double predicted1024 = c2 * (Math.log(1024) / Math.log(2));
        System.out.printf("Q2 predicted T(1024) = %.2f ms%n", predicted1024);

        long start = System.nanoTime();
        quadraticWork(20);
        long end = System.nanoTime();
        double measured = (end - start) / 1_000_000.0;
        System.out.printf("Actual measured quadraticWork(20) = %.6f ms%n", measured);
    }
}