package ProxyBooks;

import DAO.BookDAO;
import DAO.BookDAOImpl;
import Models.Book;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookProxy implements BookDAO {

    private BookDAO realDAO;
    private Map<Integer, Book> cache;

    public BookProxy() {
        this.realDAO = new BookDAOImpl();
        this.cache = new HashMap<>();
    }

    @Override
    public boolean addBook(Book book) {
        boolean result = realDAO.addBook(book);
        if (result) {
            cache.put(book.getId(), book); // تحديث الـ cache
            System.out.println("[Proxy] Added book to DB and cache: " + book.getTitle());
        } else {
            System.out.println("[Proxy] Failed to add book (maybe exists): " + book.getTitle());
        }
        return result;
    }

    @Override
    public List<Book> getAllBooks() {
        if (!cache.isEmpty()) {
            System.out.println("[Proxy] Returning books from cache");
            return List.copyOf(cache.values());
        } else {
            List<Book> books = realDAO.getAllBooks();
            for (Book b : books) cache.put(b.getId(), b); // Cache all
            System.out.println("[Proxy] Cache was empty, fetched from DB");
            return books;
        }
    }

    @Override
    public boolean updateBook(Book book) {
        boolean result = realDAO.updateBook(book);
        if (result) {
            cache.put(book.getId(), book);
            System.out.println("[Proxy] Updated book in DB and cache: " + book.getTitle());
        } else {
            System.out.println("[Proxy] Failed to update book: " + book.getTitle());
        }
        return result;
    }

    @Override
    public boolean deleteBook(int id) {
        boolean result = realDAO.deleteBook(id);
        if (result) {
            cache.remove(id);
            System.out.println("[Proxy] Deleted book from DB and cache: ID=" + id);
        } else {
            System.out.println("[Proxy] Failed to delete book: ID=" + id);
        }
        return result;
    }

    @Override
    public String getBookTitleById(int id) {
        if (cache.containsKey(id)) {
            System.out.println("[Proxy] Returning title from cache for ID=" + id);
            return cache.get(id).getTitle();
        } else {
            String title = realDAO.getBookTitleById(id);
            System.out.println("[Proxy] Fetched title from DB for ID=" + id);
            return title;
        }
    }
}
