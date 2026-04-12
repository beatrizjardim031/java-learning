package com.bea;
import java.util.Scanner;

public class AtmApp {
/*    The ATM starts with a balance of $500. Ask the user how much they want to withdraw.
Keep asking until they enter 0 to exit. */

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int balance = 500;

        System.out.printf("Your balance is: $%d", balance);
        System.out.printf("%nHow much would you like to withdraw?%n");
        int withdraw = input.nextInt();

        //While loop
        while (withdraw != 0) { // keeps running as long as the user hasnt typed 0
            if (balance >= withdraw) {
                balance -= withdraw;
                System.out.printf("%nYour balance is: $%d", (balance));
                System.out.printf("%nHow much would you like to withdraw?%n");
                withdraw = input.nextInt();


            } else {
                System.out.printf("%nInsufficient funds!%n");
                System.out.println("How much would you like to withdraw?");
                withdraw = input.nextInt();

            }
        }   System.out.printf("%nThank you for using our ATM");
        input.close();
    }



}
