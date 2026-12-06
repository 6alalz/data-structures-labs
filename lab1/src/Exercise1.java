public class Exercise1 {
    public static void main(String[] args) {
        int[] scores = {82, 74, 95, 61, 88, 100, 79, 90};
        int sum = 0;

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Index " + i + ": " + scores[i]);
            sum += scores[i];
        }

        System.out.println("Sum: " + sum);
        double average = (double) sum / scores.length;
        System.out.printf("Average: %.2f\n", average);
    }
}