package Controller;

import DAO.TransactionDAO;
import DAO.TransactionDAOImpl;
import DAO.UserDAO;
import DAO.UserDAOImpl;
import DAO.BookDAO;
import DAO.BookDAOImpl;
import Models.Transaction;
import Factory.TransactionFactory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class TransactionsController {

    private TransactionDAO transactionDAO = new TransactionDAOImpl();

    // ----------------- Validate Transaction Fields -----------------
    public boolean validateTransactionFields(String transactionIdStr, String userIdStr, String bookIdStr) {
        if (transactionIdStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, Enter Transaction ID");
            return false;
        }
        if (userIdStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, Enter User ID");
            return false;
        }
        if (bookIdStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please, Enter Book ID");
            return false;
        }
        return true;
    }

    // ----------------- Load All Transactions (Admin) -----------------
    public void loadAllTransactions(JTable transactionTable) {
        List<Transaction> transactions = transactionDAO.getAllTransactions();
        DefaultTableModel model = (DefaultTableModel) transactionTable.getModel();
        model.setRowCount(0);

        for (Transaction t : transactions) {
            model.addRow(new Object[]{
                t.getId(),
                t.getUserId(),
                t.getBookId(),
                t.getStatus()
            });
        }
    }

    // ----------------- Load Transactions for Specific User -----------------
    public void loadUserTransactions(String username, JTable transactionTable) {
        DefaultTableModel model = (DefaultTableModel) transactionTable.getModel();
        model.setRowCount(0);

        try {
            UserDAO userDAO = new UserDAOImpl();
            int userId = userDAO.getUserIdByUsername(username);

            List<Transaction> transactions = transactionDAO.getTransactionsByUser(userId);
            BookDAO bookDAO = new BookDAOImpl();

            for (Transaction t : transactions) {
                String bookTitle = bookDAO.getBookTitleById(t.getBookId());
                model.addRow(new Object[]{
                    t.getId(),
                    bookTitle,
                    t.getStatus()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading transactions: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ----------------- Add Transaction -----------------
    public void addTransaction(JTextField transactionIdField, JTextField userIdField, JTextField bookIdField, JComboBox<String> statusCombo) {
        String transaction_Id = transactionIdField.getText().trim();
        String user_Id = userIdField.getText().trim();
        String book_Id = bookIdField.getText().trim();
        String status = statusCombo.getSelectedItem().toString();
        
        if (!validateTransactionFields(transaction_Id, user_Id, book_Id)) return;

        int tid, uid, bid;
        try {
            tid = Integer.parseInt(transaction_Id);
            uid = Integer.parseInt(user_Id);
            bid = Integer.parseInt(book_Id);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "IDs must be numbers!");
            return;
        }

        Transaction t = TransactionFactory.createTransaction(tid, uid, bid, status);

        if (transactionDAO.addTransaction(t)) {
            JOptionPane.showMessageDialog(null, "Transaction added successfully!");
            resetFields( transactionIdField,  userIdField,  bookIdField);
        } else {
            JOptionPane.showMessageDialog(null, "Failed to add transaction!");
        }
    }

    // ----------------- Update Transaction -----------------
    public void updateTransaction(JTextField transactionIdField, JTextField userIdField, JTextField bookIdField, JComboBox<String> statusCombo) {

          String transaction_Id = transactionIdField.getText().trim();
        String user_Id = userIdField.getText().trim();
        String book_Id = bookIdField.getText().trim();
        String status = statusCombo.getSelectedItem().toString();
        
        if (!validateTransactionFields(transaction_Id, user_Id, book_Id)) return;

        int tid, uid, bid;
        try {
            tid = Integer.parseInt(transaction_Id);
            uid = Integer.parseInt(user_Id);
            bid = Integer.parseInt(book_Id);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "IDs must be numbers!");
            return;
        }

        Transaction t = TransactionFactory.createTransaction(tid, uid, bid, status);

        try {
            boolean success = transactionDAO.updateTransaction(t);
            if (success) {
                JOptionPane.showMessageDialog(null, "Transaction updated successfully!");
               resetFields( transactionIdField,  userIdField,  bookIdField);
            } else {
                JOptionPane.showMessageDialog(null, "Error updating transaction!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unexpected error: " + e.getMessage());
        }
    }

    // ----------------- Delete Transaction -----------------
    public void deleteTransaction(JTable transactionTable) {
        int selectedRow = transactionTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Please select a transaction to delete!");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) transactionTable.getModel();
        int transactionId = (int) model.getValueAt(selectedRow, 0);

        if (transactionDAO.deleteTransaction(transactionId)) {
            model.removeRow(selectedRow);
            JOptionPane.showMessageDialog(null, "Transaction deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Error deleting transaction.");
        }
    }
    
    // ----------------- Reset Fields -----------------
public static void resetFields(JTextField transactionIdField, JTextField userIdField, JTextField bookIdField) {
    bookIdField.setText("");
    userIdField.setText("");
    transactionIdField.setText("");
   
}

}
