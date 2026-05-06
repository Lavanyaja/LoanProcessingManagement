package service;

import dao.LoanDAO;
import model.Loan;
import util.InputValidator;
import java.util.List;

public class LoanService {

    // Service uses DAO to talk to the database
    private LoanDAO dao = new LoanDAO();

    // ─────────────────────────────────────────────────────
    // 1. APPLY FOR A LOAN
    // ─────────────────────────────────────────────────────
    public void applyLoan(String name, double amount,
                          String purpose) {

        // Validate all inputs first
        if (!InputValidator.isValidName(name)) {
            System.out.println(
                "\n  [ERROR] Name cannot be empty.");
            return;
        }
        if (!InputValidator.isValidAmount(amount)) {
            System.out.println(
                "\n  [ERROR] Amount must be greater than 0.");
            return;
        }
        if (!InputValidator.isValidPurpose(purpose)) {
            System.out.println(
                "\n  [ERROR] Purpose cannot be empty.");
            return;
        }

        // ID starts as 0 — MySQL will assign the real ID
        Loan loan = new Loan(0, name.trim(),
                             amount, purpose.trim());

        // Save to MySQL via DAO
        dao.save(loan);

        System.out.println(
            "\n  [SUCCESS] Loan saved to database!");
        System.out.println(
            "  Your Loan ID is: " + loan.getLoanId());
    }

    // ─────────────────────────────────────────────────────
    // 2. VIEW ALL LOANS
    // ─────────────────────────────────────────────────────
    public void viewAll() {
        List<Loan> list = dao.findAll();

        if (list.isEmpty()) {
            System.out.println(
                "\n  No loan applications found.");
            return;
        }

        System.out.println("\n" + "=".repeat(68));
        System.out.printf("  %-4s | %-20s | %-12s | %-12s | %s%n",
                "ID", "Name", "Amount(Rs.)",
                "Purpose", "Status");
        System.out.println("=".repeat(68));

        for (Loan l : list) {
            System.out.println("  " + l);
        }

        System.out.println("=".repeat(68));
        System.out.println("  Total: " + list.size()
                           + " application(s)");
    }

    // ─────────────────────────────────────────────────────
    // 3. APPROVE A LOAN
    // ─────────────────────────────────────────────────────
    public void approveLoan(int id) {

        if (!InputValidator.isValidId(id)) {
            System.out.println(
                "\n  [ERROR] Invalid loan ID.");
            return;
        }

        // First fetch from DB to check it exists
        Loan loan = dao.findById(id);

        if (loan == null) {
            System.out.println(
                "\n  [ERROR] Loan ID " + id
                + " not found in database.");
            return;
        }
        if (!loan.getStatus().equals("PENDING")) {
            System.out.println(
                "\n  [ERROR] Loan is already "
                + loan.getStatus()
                + ". Cannot change.");
            return;
        }

        // Update status in MySQL
        dao.updateStatus(id, "APPROVED");

        System.out.println(
            "\n  [SUCCESS] Loan ID " + id
            + " has been APPROVED.");
        System.out.println(
            "  Status updated in database.");
    }

    // ─────────────────────────────────────────────────────
    // 4. REJECT A LOAN
    // ─────────────────────────────────────────────────────
    public void rejectLoan(int id) {

        if (!InputValidator.isValidId(id)) {
            System.out.println(
                "\n  [ERROR] Invalid loan ID.");
            return;
        }

        // First fetch from DB to check it exists
        Loan loan = dao.findById(id);

        if (loan == null) {
            System.out.println(
                "\n  [ERROR] Loan ID " + id
                + " not found in database.");
            return;
        }
        if (!loan.getStatus().equals("PENDING")) {
            System.out.println(
                "\n  [ERROR] Loan is already "
                + loan.getStatus()
                + ". Cannot change.");
            return;
        }

        // Update status in MySQL
        dao.updateStatus(id, "REJECTED");

        System.out.println(
            "\n  [SUCCESS] Loan ID " + id
            + " has been REJECTED.");
        System.out.println(
            "  Status updated in database.");
    }

    // ─────────────────────────────────────────────────────
    // 5. SEARCH LOANS BY NAME
    // ─────────────────────────────────────────────────────
    public void searchByName(String keyword) {

        if (!InputValidator.isValidName(keyword)) {
            System.out.println(
                "\n  [ERROR] Search keyword is empty.");
            return;
        }

        List<Loan> results = dao.findByName(keyword);

        System.out.println(
            "\n  Search results for: \""
            + keyword + "\"");
        System.out.println("  " + "-".repeat(50));

        if (results.isEmpty()) {
            System.out.println("  No matching loans found.");
            return;
        }

        for (Loan l : results) {
            System.out.println("  " + l);
        }

        System.out.println(
            "  Found: " + results.size() + " result(s)");
    }
}