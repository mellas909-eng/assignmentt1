import java.util.Arrays;

class ArrayFlipper {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Original: " + Arrays.toString(numbers));
        reverse(numbers);
        System.out.println("Reversed: " + Arrays.toString(numbers));
    }

    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Swap elements
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}