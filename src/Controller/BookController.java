package Controller;

import DAO.BookDAO;
import Models.Book;
import Factory.BookFactory;
import Observer.Observer;
import Observer.Subject;
import ProxyBooks.BookProxy;
import DecoratorBooks.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class BookController implements Subject {

    private BookDAO bookDAO = new BookProxy();
    private List<Observer> observers = new ArrayList<>();

    // ---------------- Observer Methods ----------------
    @Override
    public void addObserver(Observer o) { observers.add(o); }

    @Override
    public void removeObserver(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers(String action, int bookId) {
        for (Observer o : observers) o.update(action, bookId);
    }

    // ----------------- Validate Book Fields -----------------
    public boolean validateBookFields(String bookIdStr, String title, String author, String category, String copyStr) {
        if (bookIdStr.isEmpty()) { JOptionPane.showMessageDialog(null, "Please, Enter Book ID"); return false; }
        if (title.isEmpty()) { JOptionPane.showMessageDialog(null, "Please, Enter Title"); return false; }
        if (author.isEmpty()) { JOptionPane.showMessageDialog(null, "Please, Enter Author name"); return false; }
        if (category.isEmpty()) { JOptionPane.showMessageDialog(null, "Please, Enter Category"); return false; }
        if (copyStr.isEmpty()) { JOptionPane.showMessageDialog(null, "Please, Enter Copies Number"); return false; }
        return true;
    }

    // ----------------- Load Books -----------------
    public void loadBooks(JTable bookTable) {
        List<Book> books = bookDAO.getAllBooks();
        DefaultTableModel model = (DefaultTableModel) bookTable.getModel();
        model.setRowCount(0);

        for (Book b : books) {
            model.addRow(new Object[]{b.getId(), b.getTitle(), b.getAuthor(), b.getCategory(), b.getCopies()});
        }
    }

    // ----------------- Add Book -----------------
    public void addBook(JTextField bookIdField, JTextField titleField, JTextField authorField, JTextField categoryField, JTextField copiesField) {
        String bookIdStr = bookIdField.getText();
        String title = titleField.getText();
        String author = authorField.getText();
        String category = categoryField.getText();
        String copyStr = copiesField.getText();

        if (!validateBookFields(bookIdStr, title, author, category, copyStr)) return;

        int bookId, copies;
        try {
            bookId = Integer.parseInt(bookIdStr);
            copies = Integer.parseInt(copyStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Book ID and Copies must be valid numbers!");
            return;
        }

        Book book = BookFactory.createBook(bookId, title, author, category, copies);

        if (bookDAO.addBook(book)) {
            JOptionPane.showMessageDialog(null, "Book added successfully!");
            notifyObservers("Add", book.getId());

            BookComponent decoratedBook = new BookWithDiscount( new BookWithPrice(new BaseBook(book), 25.5), 10);
            System.out.println("[Decorator] " + decoratedBook.getDescription());

            resetFields(bookIdField, titleField, authorField, categoryField, copiesField);
        } else {
            JOptionPane.showMessageDialog(null, "Book already exists!");
        }
    }

    // ----------------- Update Book -----------------
    public void updateBook(JTextField bookIdField, JTextField titleField, JTextField authorField, JTextField categoryField, JTextField copiesField) {
        String bookIdStr = bookIdField.getText();
        String title = titleField.getText();
        String author = authorField.getText();
        String category = categoryField.getText();
        String copyStr = copiesField.getText();

        if (!validateBookFields(bookIdStr, title, author, category, copyStr)) return;

        int bookId, copies;
        try {
            bookId = Integer.parseInt(bookIdStr);
            copies = Integer.parseInt(copyStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Book ID and Copies must be valid numbers!");
            return;
        }

        Book updatedBook = BookFactory.createBook(bookId, title, author, category, copies);

        if (bookDAO.updateBook(updatedBook)) {
            JOptionPane.showMessageDialog(null, "Book updated successfully!");
            notifyObservers("Update", updatedBook.getId());

            BookComponent decoratedBook = new BookWithDiscount(new BookWithPrice(new BaseBook(updatedBook), 25.5), 10);
            System.out.println("[Decorator] " + decoratedBook.getDescription());
           

            resetFields(bookIdField, titleField, authorField, categoryField, copiesField);
        } else {
            JOptionPane.showMessageDialog(null, "Update failed!");
        }
    }

    // ----------------- Delete Book -----------------
    public void deleteBook(JTable bookTable) {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) { JOptionPane.showMessageDialog(null, "Please select a book to delete!"); return; }
        DefaultTableModel model = (DefaultTableModel) bookTable.getModel();
        int bookId = (int) model.getValueAt(selectedRow, 0);

        if (bookDAO.deleteBook(bookId)) {
            JOptionPane.showMessageDialog(null, "Book deleted successfully!");
            notifyObservers("Delete", bookId);
            System.out.println("[Decorator] Book ID=" + bookId + " deleted (no description needed)");
            loadBooks(bookTable);
        } else {
            JOptionPane.showMessageDialog(null, "Delete failed!");
        }
    }

    // ----------------- Reset Fields -----------------
    public static void resetFields(JTextField bookIdField, JTextField titleField, JTextField authorField, JTextField categoryField, JTextField copiesField) {
        bookIdField.setText("");
        titleField.setText("");
        authorField.setText("");
        categoryField.setText("");
        copiesField.setText("");
    }
}
