import java.util.Arrays;

public class Exercise3 {
    public static void main(String[] args) {
        int[] scores = {82, 74, 95, 61, 88, 100, 79, 90};

        System.out.println("Array before reverse: " + Arrays.toString(scores));
        reverse(scores);
        System.out.println("Array after reverse: " + Arrays.toString(scores));
    }

    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}