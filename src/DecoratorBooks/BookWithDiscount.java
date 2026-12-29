package DecoratorBooks;

public class BookWithDiscount extends BookDecorator {

    private double discount; // نسبة الخصم %

    public BookWithDiscount(BookComponent book, double discount) {
        super(book);
        this.discount = discount;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " | Discount: " + discount + "%";
    }
}
