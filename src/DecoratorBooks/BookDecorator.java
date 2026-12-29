package DecoratorBooks;

import Models.Book;

public abstract class BookDecorator implements BookComponent {
    protected BookComponent wrappedBook;

    public BookDecorator(BookComponent book) {
        this.wrappedBook = book;
    }

    @Override
    public Book getBook() {
        return wrappedBook.getBook();
    }

    @Override
    public String getDescription() {
        return wrappedBook.getDescription();
    }
}
