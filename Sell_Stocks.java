import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[6];

        for (int i = 0; i < 6; i++)
            a[i] = sc.nextInt();

        int min = a[0], profit = 0;
        int buy = 0, sell = 0;

        for (int i = 1; i < 6; i++) {
            if (a[i] - min > profit) {
                profit = a[i] - min;
                buy = min;
                sell = a[i];
            }
            min = Math.min(min, a[i]);
        }

        System.out.println("Best Trade Profit: Rs " + profit
            + " (Buy @ Rs " + buy
            + ", Sell @ Rs " + sell + ")");
    }
}
