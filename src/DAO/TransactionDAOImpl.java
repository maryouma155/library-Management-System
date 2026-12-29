package DAO;

import DBConnection.DatabaseConnection;
import Factory.TransactionFactory;
import Models.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class TransactionDAOImpl implements TransactionDAO {
    Connection con = DatabaseConnection.getInstance().getConnection();

    @Override
    public boolean addTransaction(Transaction t) {
        try {

            PreparedStatement checkUser = con.prepareStatement("SELECT * FROM users WHERE id=?");
            checkUser.setInt(1, t.getUserId());
            ResultSet rsUser = checkUser.executeQuery();
            if (!rsUser.next()) {
                JOptionPane.showMessageDialog(null, "User ID does not exist!");
                rsUser.close();
                checkUser.close();
                return false;
            }
            rsUser.close(); checkUser.close();

            // تحقق من وجود الكتاب
            PreparedStatement checkBook = con.prepareStatement("SELECT * FROM books WHERE id=?");
            checkBook.setInt(1, t.getBookId());
            ResultSet rsBook = checkBook.executeQuery();
            if (!rsBook.next()) {
                JOptionPane.showMessageDialog(null, "Book ID does not exist!");
                rsBook.close(); checkBook.close();
                return false;
            }
            rsBook.close();
            checkBook.close();
            // إضافة المعاملة
            String sql = "INSERT INTO transactions (id, user_id, book_id, status) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, t.getId());
            pst.setInt(2, t.getUserId());
            pst.setInt(3, t.getBookId());
            pst.setString(4, t.getStatus());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateTransaction(Transaction t) {
        try {

            // تحقق من وجود المستخدم
            PreparedStatement checkUser = con.prepareStatement("SELECT * FROM users WHERE id=?");
            checkUser.setInt(1, t.getUserId());
            ResultSet rsUser = checkUser.executeQuery();
            if (!rsUser.next()) {
                JOptionPane.showMessageDialog(null, "User ID does not exist!");
                rsUser.close(); checkUser.close();
                return false;
            }
            rsUser.close(); checkUser.close();

            // تحقق من وجود الكتاب
            PreparedStatement checkBook = con.prepareStatement("SELECT * FROM books WHERE id=?");
            checkBook.setInt(1, t.getBookId());
            ResultSet rsBook = checkBook.executeQuery();
            if (!rsBook.next()) {
                JOptionPane.showMessageDialog(null, "Book ID does not exist!");
                rsBook.close(); checkBook.close();
                return false;
            }
            rsBook.close(); checkBook.close();

            // تحديث المعاملة
            String sql = "UPDATE transactions SET user_id=?, book_id=?, status=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, t.getUserId());
            pst.setInt(2, t.getBookId());
            pst.setString(3, t.getStatus());
            pst.setInt(4, t.getId());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteTransaction(int id) {
        try {
            PreparedStatement pst = con.prepareStatement("DELETE FROM transactions WHERE id=?");
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Transaction> getAllTransactions() {
        List<Transaction> list = new ArrayList<>();
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM transactions");

            while (rs.next()) {
                Transaction t = TransactionFactory.createTransaction(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("book_id"),
                        rs.getString("status")
                );
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Transaction getTransactionById(int id) {
        try {
            PreparedStatement pst = con.prepareStatement("SELECT * FROM transactions WHERE id=?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return TransactionFactory.createTransaction(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("book_id"),
                        rs.getString("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Transaction> getTransactionsByUser(int userId) {
        List<Transaction> list = new ArrayList<>();
        try {
            PreparedStatement pst = con.prepareStatement("SELECT * FROM transactions WHERE user_id=?");
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Transaction t = TransactionFactory.createTransaction(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("book_id"),
                        rs.getString("status")
                );
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
