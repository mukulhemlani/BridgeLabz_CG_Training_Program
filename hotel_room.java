import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();
        boolean peak = sc.next().equalsIgnoreCase("Yes");
        boolean weekend = sc.next().equalsIgnoreCase("Yes");
        boolean breakfast = sc.next().equalsIgnoreCase("Yes");

        double rate;

        switch (room) {
            case 'S':
                rate = 2500;
                break;
            case 'D':
                rate = 4000;
                break;
            case 'U':
                rate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }

        if (peak) {
            rate += rate * 0.25;
        }

        if (weekend) {
            rate += 500;
        }

        if (breakfast) {
            rate += 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}
