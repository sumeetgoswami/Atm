import java.util.Scanner;

class Atm {

    float balance=1100;
    int PIN = 123;

    public void Pincheck() {
        System.out.println("enter the pin");
        // Scanner sc = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        int pin = sc.nextInt();
        if (pin == PIN) {
            menu();
        } else {
            System.out.println("wrong pin entered");
        }
    }

    public void menu() {
        System.out.println("Enter your choice ");
        System.out.println("1.check Balance");
        System.out.println("2.withdraw Balance");
        System.out.println("3.Deposite Balance");
        System.out.println("4.Exit");

        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt();

        if (opt == 1) {
            checkBalance();
        } else if (opt == 2) {
            withdrawBalance();

        } else if (opt == 3) {
            DepositeBalance();
        } else if (opt == 4) {
            System.exit(0);
        } else {
            System.out.println("Invalid choice");
        }

    }

    public void checkBalance() {
        System.out.println("the balance=== " + balance);
        menu();
    }

    public void withdrawBalance() {
        System.out.println("Enter the amount to withdraw");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        if (amount > balance) {
            System.out.println("Insufficient balance");
            menu();

        } else {
            balance -= amount;

            System.out.println("amount withdraw succesfully");
            menu();
        }

    }

    public void DepositeBalance() {
        System.out.println("Enter the amount to deposite");
        Scanner sc = new Scanner(System.in);

        float amount = sc.nextFloat();
        balance += amount;
        System.out.println("deposite sucessfully");
        menu();

    }

}

public class ATMMachine {
    public static void main(String[] args) {
        Atm atm = new Atm();
        atm.Pincheck();

    }
}