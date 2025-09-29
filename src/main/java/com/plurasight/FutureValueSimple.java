import java.util.Scanner;

public class FutureValueSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // get info from user
        System.out.print("Deposit amount: ");
        double deposit = sc.nextDouble();

        System.out.print("Annual interest rate (like 1.75 for 1.75%): ");
        double rate = sc.nextDouble() / 100; // turn % into decimal

        System.out.print("Number of years: ");
        int years = sc.nextInt();

        // do the math
        double futureValue = deposit * Math.pow(1 + rate / 365, 365 * years);
        double interest = futureValue - deposit;

        // show answers
        System.out.println("Future Value = $" + String.format("%.2f", futureValue));
        System.out.println("Total Interest = $" + String.format("%.2f", interest));

        sc.close();
    }
}
