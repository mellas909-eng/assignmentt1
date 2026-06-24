public class ReceiptCalculator {
    public static void main(String[] args) {
        // The list of "prices" hidden inside the array
        double[] prices = { 12.50, 5.99, 3.25, 10.00, 2.45 };

        double totalScore = 0.0;

        // Loop through each item, adding its value to the total
        for (int i = 0; i < prices.length; i++) {
            totalScore += prices[i];
            System.out.println("Item " + (i + 1) + ": Added $" + prices[i] + " | Running Total: $" + totalScore);
        }

        // Print out the final total score/receipt sum
        System.out.println("----------------------------------");
        System.out.println("Total Score: $" + totalScore);
    }
}