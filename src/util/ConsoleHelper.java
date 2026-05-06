package util;

import java.util.Scanner;

public class ConsoleHelper {

    // Prints the main menu
    public static void printMenu() {
        System.out.println(
            "\n+--------------------------------------+");
        System.out.println(
            "|     LOAN MANAGEMENT SYSTEM           |");
        System.out.println(
            "+--------------------------------------+");
        System.out.println(
            "|  1. Apply for a Loan                 |");
        System.out.println(
            "|  2. View All Loan Applications       |");
        System.out.println(
            "|  3. Approve a Loan                   |");
        System.out.println(
            "|  4. Reject a Loan                    |");
        System.out.println(
            "|  5. Search Loans by Name             |");
        System.out.println(
            "|  6. Exit                             |");
        System.out.println(
            "+--------------------------------------+");
    }

    // Reads an integer safely
    // Returns -1 if user types something invalid
    public static int readInt(Scanner sc) {
        int v = -1;
        if (sc.hasNextInt()) {
            v = sc.nextInt();
        } else {
            sc.next();   // discard invalid input
        }
        sc.nextLine();   // consume leftover newline
        return v;
    }

    // Reads a double safely
    // Returns 0.0 if user types something invalid
    public static double readDouble(Scanner sc) {
        double v = 0.0;
        if (sc.hasNextDouble()) {
            v = sc.nextDouble();
        } else {
            sc.next();   // discard invalid input
        }
        sc.nextLine();   // consume leftover newline
        return v;
    }
}