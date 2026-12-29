package Factory;

import Models.Transaction;

public class TransactionFactory {

    public static Transaction createTransaction(int id, int userId, int bookId, String status) {
        return new Transaction(id, userId, bookId, status);
    }
}
