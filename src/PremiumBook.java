public class PremiumBook implements BookInterface {
    private BookInterface decoratedBook;

    public PremiumBook(BookInterface book) {
        this.decoratedBook = book;
    }

    @Override
    public void borrowBook(User user) {
        System.out.println("Applying Premium Status for " + user.getName());
        decoratedBook.borrowBook(user);
    }

    @Override
    public void returnBook() {
        decoratedBook.returnBook();
    }

    @Override
    public String getTitle() {
        return decoratedBook.getTitle();
    }

    @Override
    public int getBorrowDuration() {
        return decoratedBook.getBorrowDuration() + 10;
    }
}