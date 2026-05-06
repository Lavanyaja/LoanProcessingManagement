package dao;

import model.Loan;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO implements ILoanDAO {

    // ─────────────────────────────────────────────────────
    // 1. SAVE — INSERT new loan into database
    // ─────────────────────────────────────────────────────
    @Override
    public void save(Loan loan) {
        String sql = "INSERT INTO loans " +
                     "(applicant_name, amount, purpose, status)" +
                     " VALUES (?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getConnection();

            // RETURN_GENERATED_KEYS → get the auto ID from MySQL
            PreparedStatement ps = conn.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, loan.getApplicantName());
            ps.setDouble(2, loan.getAmount());
            ps.setString(3, loan.getPurpose());
            ps.setString(4, loan.getStatus());

            ps.executeUpdate();

            // Read the ID that MySQL generated
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                loan.setLoanId(rs.getInt(1));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to save loan.");
            e.printStackTrace();
        }
    }

    // ─────────────────────────────────────────────────────
    // 2. FIND BY ID — SELECT WHERE loan_id = ?
    // ─────────────────────────────────────────────────────
    @Override
    public Loan findById(int id) {
        String sql = "SELECT * FROM loans WHERE loan_id = ?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to find loan.");
            e.printStackTrace();
        }
        return null;  // loan not found
    }

    // ─────────────────────────────────────────────────────
    // 3. FIND ALL — SELECT * FROM loans
    // ─────────────────────────────────────────────────────
    @Override
    public List<Loan> findAll() {
        List<Loan> list = new ArrayList<>();
        String sql = "SELECT * FROM loans";
        try {
            Connection conn = DBConnection.getConnection();
            Statement st    = conn.createStatement();
            ResultSet rs    = st.executeQuery(sql);

            while (rs.next()) {
                list.add(mapRow(rs));
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to fetch loans.");
            e.printStackTrace();
        }
        return list;
    }

    // ─────────────────────────────────────────────────────
    // 4. FIND BY NAME — SELECT WHERE name LIKE '%keyword%'
    // ─────────────────────────────────────────────────────
    @Override
    public List<Loan> findByName(String keyword) {
        List<Loan> list = new ArrayList<>();
        String sql = "SELECT * FROM loans " +
                     "WHERE applicant_name LIKE ?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            // % means match anything before/after keyword
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println("[ERROR] Search failed.");
            e.printStackTrace();
        }
        return list;
    }

    // ─────────────────────────────────────────────────────
    // 5. UPDATE STATUS — UPDATE SET status WHERE loan_id
    // ─────────────────────────────────────────────────────
    @Override
    public void updateStatus(int loanId, String status) {
        String sql = "UPDATE loans SET status = ? " +
                     "WHERE loan_id = ?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, loanId);
            ps.executeUpdate();

            ps.close();

        } catch (SQLException e) {
            System.out.println("[ERROR] Update failed.");
            e.printStackTrace();
        }
    }

    // ─────────────────────────────────────────────────────
    // HELPER — converts one ResultSet row into a Loan object
    // ─────────────────────────────────────────────────────
    private Loan mapRow(ResultSet rs) throws SQLException {
        Loan loan = new Loan(
            rs.getInt("loan_id"),
            rs.getString("applicant_name"),
            rs.getDouble("amount"),
            rs.getString("purpose")
        );
        loan.setStatus(rs.getString("status"));
        return loan;
    }
}