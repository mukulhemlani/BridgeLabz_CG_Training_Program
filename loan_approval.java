import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int creditScore = sc.nextInt();
        double income = sc.nextDouble();
        double debt = sc.nextDouble();

        String decision;

        if (creditScore < 600) {
            decision = "Rejected";
        } else if (creditScore >= 750 && debt <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (creditScore < 750 && debt <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }
        System.out.println("Loan Decision: " + decision );
    }
}
