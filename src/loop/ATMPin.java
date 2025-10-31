package loop;

import java.util.Scanner;

public class ATMPin {
    Double amount = 10000.00;
    public void withdraw (double amount){
        if (this.amount >= amount) {
            this.amount -= amount;
            System.out.println("Please collect your cash: $" + amount );
        }else{
            System.out.println("Insufficient funds");
        }

    }
    public void deposit (double amount){
        this.amount += amount;
        System.out.println("Your new balance is " + this.amount);
    }
    public void checkBalance(){
        System.out.println("Your current balance is " + this.amount);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final int correctPin = 4687;
        int incorrectPinCount = 0;
        boolean accessGranted = false;

        System.out.println("Welcome to ATM!");
        System.out.println("Please insert your card number:");
        System.out.println(".............Reading the card......................");
        do {
            System.out.print("Enter your PIN: ");
            int userPin = in.nextInt();

            if (userPin == correctPin) {
                System.out.println("Access granted.");
                System.out.println("What would you like to do?");
                accessGranted = true;
                break; // exit the loop once correct PIN is entered
            } else {
                incorrectPinCount++;
                if (incorrectPinCount == 4) {
                    System.out.println("Invalid PIN. Last try!");
                } else if (incorrectPinCount < 5) {
                    System.out.println("Invalid PIN. Try again.");
                }
            }
        } while (incorrectPinCount < 5);

        if (!accessGranted) {
            System.out.println("Too many incorrect attempts. Access blocked.");
        }
        ATMPin atm = new ATMPin();

        int choice;
        do {
            System.out.println("\n==== ATM MENU ====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmt = in.nextDouble();
                    atm.deposit(depositAmt);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmt = in.nextDouble();
                    atm.withdraw(withdrawAmt);
                    break;
                case 4:
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);
    }

}
