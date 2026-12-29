package DAO;
import DBConnection.DatabaseConnection;
import Factory.BookFactory;
import Models.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAOImpl implements BookDAO {
    Connection con = DatabaseConnection.getInstance().getConnection();

    @Override
    public boolean addBook(Book book) {
        try {
            // Check if exists
            PreparedStatement check = con.prepareStatement("SELECT * FROM books WHERE id=?");
            check.setInt(1, book.getId());
            ResultSet rs = check.executeQuery();

            if (rs.next()) return false; // already exists

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO books (id, title, author, category, copies) VALUES (?, ?, ?, ?, ?)");
            pst.setInt(1, book.getId());
            pst.setString(2, book.getTitle());
            pst.setString(3, book.getAuthor());
            pst.setString(4, book.getCategory());
            pst.setInt(5, book.getCopies());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books");

            while (rs.next()) {
                Book b = BookFactory.createBook(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("copies")
                );
                list.add(b);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    @Override
    public boolean updateBook(Book book) {
        try {
            PreparedStatement pst = con.prepareStatement(
                "UPDATE books SET title=?, author=?, category=?, copies=? WHERE id=?");

            pst.setString(1, book.getTitle());
            pst.setString(2, book.getAuthor());
            pst.setString(3, book.getCategory());
            pst.setInt(4, book.getCopies());
            pst.setInt(5, book.getId());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteBook(int id) {
        try {
            PreparedStatement pst = con.prepareStatement("DELETE FROM books WHERE id=?");
            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    
     @Override
    public String getBookTitleById(int id) {
        String title = "";
        try {
            PreparedStatement pst = con.prepareStatement("SELECT title FROM books WHERE id=?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
                title = rs.getString("title");
            }
            rs.close();
            pst.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return title;
    }
}
