import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zn = sc.next().toUpperCase().charAt(0);
        double wt = sc.nextDouble();
        String haz = sc.next();
        String pri = sc.next();

        double rate = 0;

        if (zn == 'N') {
            rate = 12;
        } else if (zn == 'S') {
            rate = 15;
        } else if (zn == 'E') {
            rate = 18;
        } else if (zn == 'W') {
            rate = 14;
        }

        double base = wt * rate;
        double hf = 0, ef = 0;

        if (wt > 50) {
            hf = base * 0.10;
        }

        if (haz.equalsIgnoreCase("Yes")) {
            ef = 500;
        }

        double ttl = base + hf + ef;

        if (pri.equalsIgnoreCase("Yes")) {
            ttl *= 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", hf);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", ef);
        System.out.printf("Priority Total    : Rs %.2f%n", ttl);

        sc.close();
    }
}
