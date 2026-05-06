package loanapp;

import service.LoanService;
import util.ConsoleHelper;
import util.DBConnection;
import java.util.Scanner;

public class Main { 

    public static void main(String[] args) {

        Scanner     sc  = new Scanner(System.in);
        LoanService svc = new LoanService();

        System.out.println(
            "════════════════════════════════════════");
        System.out.println(
            "  LOAN PROCESSING MANAGEMENT SYSTEM    ");
        System.out.println(
            "════════════════════════════════════════");

        while (true) {

            ConsoleHelper.printMenu();
            System.out.print("Enter choice (1-6): ");
            int choice = ConsoleHelper.readInt(sc);

            switch (choice) {

                case 1:
                    System.out.print(
                        "\nApplicant Name   : ");
                    String name = sc.nextLine().trim();

                    System.out.print(
                        "Loan Amount (Rs.): ");
                    double amt = 
                        ConsoleHelper.readDouble(sc);

                    System.out.print(
                        "Purpose          : ");
                    String pur = sc.nextLine().trim();

                    svc.applyLoan(name, amt, pur);
                    break;

                case 2:
                    svc.viewAll();
                    break;

                case 3:
                    System.out.print(
                        "\nEnter Loan ID to approve: ");
                    int approveId = 
                        ConsoleHelper.readInt(sc);
                    svc.approveLoan(approveId);
                    break;

                case 4:
                    System.out.print(
                        "\nEnter Loan ID to reject: ");
                    int rejectId = 
                        ConsoleHelper.readInt(sc);
                    svc.rejectLoan(rejectId);
                    break;

                case 5:
                    System.out.print(
                        "\nSearch by name: ");
                    String keyword = 
                        sc.nextLine().trim();
                    svc.searchByName(keyword);
                    break;

                case 6:
                    System.out.println(
                        "\nGoodbye! Thank you.");
                    DBConnection.closeConnection();
                    sc.close();
                    return;

                default:
                    System.out.println(
                        "\n  Invalid choice." +
                        " Please enter 1 to 6.");
            }

            System.out.println(
                "\nPress ENTER to continue...");
            sc.nextLine();
        }
    }
}