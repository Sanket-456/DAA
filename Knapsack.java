public class Knapsack {

    public static int knapsack(int maxWeight, int[] weights, int[] values, int itemCount) {
        int[][] table = new int[itemCount + 1][maxWeight + 1];

        for (int i = 0; i <= itemCount; i++) {
            for (int w = 0; w <= maxWeight; w++) {
                if (i == 0 || w == 0) {
                    table[i][w] = 0;
                } else if (weights[i - 1] <= w) {
                    int take = values[i - 1] + table[i - 1][w - weights[i - 1]];
                    int skip = table[i - 1][w];
                    table[i][w] = Math.max(take, skip);
                } else {
                    table[i][w] = table[i - 1][w];
                }
            }
        }

        return table[itemCount][maxWeight];
    }

    public static void main(String[] args) {
        int[] values = {60, 100, 120};
        int[] weights = {10, 15, 30};
        int maxBagWeight = 50;
        int items = values.length;

        int maxValue = knapsack(maxBagWeight, weights, values, items);

        System.out.println("Maximum value in knapsack: " + maxValue);
    }
}

