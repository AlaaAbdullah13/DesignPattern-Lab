public class Main {
    public static void main(String[] args) {
        LibraryService AlexLibrary = LibraryService.getInstance();
        AlexLibrary.addBook(BookFactory.createBook("PHYSICAL", "Harry Potter"));
        AlexLibrary.addBook(BookFactory.createBook("EBOOK", "Java Programming"));
        AlexLibrary.addBook(BookFactory.createBook("HISTORICAL", "WWII History"));

        BookInterface book = new PhysicalBook("The Great Gatsby");
        book = new PremiumBook(book);

        User premiumUser = new User("John", true);
        User regularUser = new User("Jane", false);

        System.out.println("--- Testing EBook Proxy ---");
        AlexLibrary.borrowBook("Java Programming", premiumUser);
        AlexLibrary.borrowBook("Java Programming", regularUser);

    }
}
