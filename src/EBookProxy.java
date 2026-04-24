public class EBookProxy implements BookInterface {
    private EBook realEBook;

    public EBookProxy(String title) {
        this.realEBook = new EBook(title);
    }

    @Override
    public void borrowBook(User user) {
        if (user.isPremium()) {
            realEBook.borrowBook(user);
        } else {
            System.out.println("Access Denied: " + user.getName() + " does not have a premium account to borrow EBook: "
                    + realEBook.getTitle());
        }
    }

    @Override
    public void returnBook() {
        realEBook.returnBook();
    }

    @Override
    public int getBorrowDuration() {
        return realEBook.getBorrowDuration();
    }

    @Override
    public String getTitle() {
        return realEBook.getTitle();
    }
}
