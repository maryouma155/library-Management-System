package DecoratorBooks;

public class BookWithPrice extends BookDecorator {

    private double price;

    public BookWithPrice(BookComponent book, double price) {
        super(book);
        this.price = price;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " | Price: $" + price;
    }
}
