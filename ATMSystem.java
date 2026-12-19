import java.util.Scanner;

public class ATMSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000;
        int pin = 1234;

        System.out.println("Welcome to ATM!");
        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != pin) {
            System.out.println("Wrong PIN! Bye.");
            return;
        }

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Your Balance: " + balance);
            } else if (choice == 2) {
                System.out.print("Enter amount to deposit: ");
                double amount = sc.nextDouble();
                balance = balance + amount;
                System.out.println("Deposited! New Balance: " + balance);
            } else if (choice == 3) {
                System.out.print("Enter amount to withdraw: ");
                double amount = sc.nextDouble();
                if (amount > balance) {
                    System.out.println("Not enough balance!");
                } else {
                    balance = balance - amount;
                    System.out.println("Withdrawn! New Balance: " + balance);
                }
            } else if (choice == 4) {
                System.out.println("Thank you! Bye.");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
