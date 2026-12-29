package DAO;
import Models.Book;
import java.util.List;

public interface BookDAO {
    boolean addBook(Book book);
    List<Book> getAllBooks();
    boolean updateBook(Book book);
    boolean deleteBook(int id);
    String getBookTitleById(int id);
}
