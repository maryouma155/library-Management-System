package Factory;

import Models.Book;

public class BookFactory {

    public static Book createBook(int id, String title, String author, String category, int copies) {
        return new Book(id, title, author, category, copies);
    }
}
