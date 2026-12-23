public class a2 {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            // find minimum price
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
            // calculate profit
            else if (prices[i] - minPrice > maxProfit) {
                maxProfit = prices[i] - minPrice;
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
    }
}
