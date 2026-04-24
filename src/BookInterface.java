public interface BookInterface {
     void borrowBook(User user);

     void returnBook();

     String getTitle();

     default int getBorrowDuration() {
          return 14;
     };
}
