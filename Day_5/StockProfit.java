package Day_5;


import java.util.Scanner;

public class StockProfit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 6;
        int[] price = new int[n];

        System.out.println("Enter stock prices:");

        for (int i = 0; i < n; i++) {
            price[i] = sc.nextInt();
        }

        int minPrice = price[0];
        int buyPrice = price[0];
        int sellPrice = price[0];
        int maxProfit = 0;

        for (int i = 1; i < n; i++) {

            int profit = price[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = price[i];
            }

            if (price[i] < minPrice) {
                minPrice = price[i];
            }
        }

        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }

        sc.close();
    }
}

