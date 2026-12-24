import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[6];

        for (int i = 0; i < 6; i++)
            a[i] = sc.nextInt();

        Arrays.sort(a);

        int count = 1, max = 1;

        for (int i = 1; i < 6; i++) {
            if (a[i] == a[i - 1])
                continue;

            if (a[i] == a[i - 1] + 1)
                count++;
            else
                count = 1;

            max = Math.max(max, count);
        }

        System.out.println("Longest Consecutive Run Length: " + max);
    }
}
