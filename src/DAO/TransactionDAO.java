/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

// TransactionDAO.java
import Models.Transaction;
import java.util.List;

public interface TransactionDAO {
    boolean addTransaction(Transaction t);
    boolean updateTransaction(Transaction t);
    boolean deleteTransaction(int id);
    List<Transaction> getAllTransactions();
    Transaction getTransactionById(int id);
    List<Transaction> getTransactionsByUser(int userId);
    
}

