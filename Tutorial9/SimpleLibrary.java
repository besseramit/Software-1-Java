public class SimpleLibrary extends Library {
    @Override
    public void borrowBook(String title, String user){
        try {
            super.borrowBook(title, user);
        } catch (BookNotFoundException e) {
            System.out.println("Book not found in Library :(");
        }
    }

    @Override
    public void returnBook(String title, String user) {
        try {
            super.returnBook(title, user);
        } catch (UserNotFoundException e) {
            System.out.println("User not found :(");
        } catch (BookNotFoundException e) {
            System.out.println("Book not found in Library :(");
        }
    }
}
