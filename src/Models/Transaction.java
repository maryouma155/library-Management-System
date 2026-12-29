package Models;

public class Transaction {
    private int id;
    private int userId;
    private int bookId;
    private String status;

    public Transaction(int id, int userId, int bookId, String status) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.status = status;
    }

    // getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getBookId() { return bookId; }
    public String getStatus() { return status; }

}
