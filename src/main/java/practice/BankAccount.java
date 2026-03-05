package practice;

import java.util.Scanner;

public class BankAccount {
    private String ownerName = "Stefan";
    private static int balance = 1000;

    private static int cashIn() {
        Scanner putCashToCard = new Scanner(System.in);
        System.out.println("Enter ur money amount: ");
        int num = putCashToCard.nextInt();
        balance += num;
        System.out.printf("You put : %d \n", num);
        return num;
    }

    private static void getCurrentBalance() {
        System.out.println("Ur current balance: " + balance);
    }

    private static void cashOut() {
        Scanner outCashToCard = new Scanner(System.in);
        System.out.println("Enter money amount which u wonna get: ");
        int num1 = outCashToCard.nextInt();
        if (balance >= num1) {
            balance -= num1;
            System.out.println("Wait ur money in 20 sec...");
        } else {
            System.out.println("U don't have enough money");
        }

    }


    public static void main(String[] args) {
        BankAccount.cashIn();
        BankAccount.getCurrentBalance();
        BankAccount.cashOut();
        BankAccount.getCurrentBalance();
    }
}
