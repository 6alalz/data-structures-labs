public class Exercise2 {
    public static void main(String[] args) {
        int[] scores = {82, 74, 95, 61, 88, 100, 79, 90};

        int max = findMax(scores);
        int min = findMin(scores);
        int maxIndex = -1;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == max) {
                maxIndex = i;
                break;
            }
        }

        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
        System.out.println("Index of maximum value: " + maxIndex);
    }

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int j : arr) {
            if (j > max) max = j;
        }
        return max;
    }

    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int j : arr) {
            if (j < min) min = j;
        }
        return min;
    }
}