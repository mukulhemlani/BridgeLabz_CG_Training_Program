import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double inc = sc.nextDouble();
        double tx;

        if (inc <= 300000) {
            tx = 0;
        } else if (inc <= 700000) {
            tx = (inc - 300000) * 0.05;
        } else if (inc <= 1200000) {
            tx = 20000 + (inc - 700000) * 0.10;
        } else {
            tx = 70000 + (inc - 1200000) * 0.15;
        }

        double cs = tx * 0.04;
        double ttl = tx + cs;
        double net = inc - ttl;

        System.out.printf("Base Tax       : Rs %.2f%n", tx);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cs);
        System.out.printf("Total Tax      : Rs %.2f%n", ttl);
        System.out.printf("Net Take-Home  : Rs %.2f%n", net);

        sc.close();
    }
}
