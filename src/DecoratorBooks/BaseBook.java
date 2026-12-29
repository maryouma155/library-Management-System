package DecoratorBooks;

import Models.Book;

public class BaseBook implements BookComponent {

    private Book book;

    public BaseBook(Book book) {
        this.book = book;
    }

    @Override
    public String getDescription() {
        return book.getTitle() + " by " + book.getAuthor() + " | Category: " + book.getCategory() + " | Copies: " + book.getCopies();
    }

    @Override
    public Book getBook() {
        return book;
    }
}
