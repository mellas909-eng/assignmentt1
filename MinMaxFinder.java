public class MinMaxFinder {
    public static void main(String[] args) {
        // The crowd of numbers
        int[] numbers = {45, 12, 78, 3, 99, 22, -5};

        // Assume the first person is both the shortest and tallest champion to start
        int min = numbers[0];
        int max = numbers[0];

        // Scan the rest of the crowd
        for (int i = 1; i < numbers.length; i++) {
            // If we find someone shorter, they are the new minimum champion
            if (numbers[i] < min) {
                min = numbers[i];
            }
            // If we find someone taller, they are the new maximum champion
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Minimum value found: " + min);
        System.out.println("Maximum value found: " + max);
    }
}