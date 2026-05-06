package model;

public class Loan {

    private int    loanId;
    private String applicantName;
    private double amount;
    private String purpose;
    private String status;   // PENDING | APPROVED | REJECTED

    // Constructor
    // Note: loanId starts as 0
    // MySQL will assign the real ID automatically
    public Loan(int loanId, String applicantName,
                double amount, String purpose) {
        this.loanId        = loanId;
        this.applicantName = applicantName;
        this.amount        = amount;
        this.purpose       = purpose;
        this.status        = "PENDING";
    }

    // ── Getters ──────────────────────────────────────────
    public int    getLoanId()        { return loanId; }
    public String getApplicantName() { return applicantName; }
    public double getAmount()        { return amount; }
    public String getPurpose()       { return purpose; }
    public String getStatus()        { return status; }

    // ── Setters ──────────────────────────────────────────

    // NEW: needed because MySQL assigns the ID after INSERT
    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    // Status changes when loan is approved or rejected
    public void setStatus(String status) {
        this.status = status;
    }

    // ── toString: how loan looks when printed ────────────
    @Override
    public String toString() {
        return String.format(
            "ID:%-4d | Name:%-20s | Rs.%-10.2f | %-12s | %s",
            loanId, applicantName, amount, purpose, status);
    }
}