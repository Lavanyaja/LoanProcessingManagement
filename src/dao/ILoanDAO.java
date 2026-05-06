package dao;

import model.Loan;
import java.util.List;

public interface ILoanDAO {

    // Save a new loan to the database
    void save(Loan loan);

    // Find one loan by its ID
    Loan findById(int id);

    // Get all loans from the database
    List<Loan> findAll();

    // Search loans by applicant name
    List<Loan> findByName(String keyword);

    // Update loan status (APPROVED or REJECTED)
    void updateStatus(int loanId, String status);
}