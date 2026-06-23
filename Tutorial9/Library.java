import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;

public class Library {
    private Map<String, Integer> inventory;
    private Map<String, List<String>> borrowedBooks;
    private Map<String, Queue<String>> waitingList;

    public Library() {
        inventory = new HashMap<>();
        borrowedBooks = new HashMap<>();
        waitingList = new HashMap<>();
    }

    public void addBook(String title, int copies) {
        inventory.put(title, copies);
    }

    public void borrowBook(String title, String user) throws BookNotFoundException{
        if (!inventory.containsKey(title)) throw new BookNotFoundException("Book not found");
        if (inventory.get(title) > 0) {
            borrowedBooks.putIfAbsent(user, new ArrayList<>());
            borrowedBooks.get(user).add(title);
            inventory.put(title, inventory.get(title) - 1);
        }
        else {
            waitingList.putIfAbsent(title, new LinkedList<>());
            Queue<String> bookWaitingList = waitingList.get(title);
            if (!bookWaitingList.contains(user)) {
                bookWaitingList.add(user);
            }
        }
    }

    public void returnBook(String title, String user) throws BookNotFoundException, UserNotFoundException{
        if (!borrowedBooks.containsKey(user)) throw new UserNotFoundException("User not found");

        borrowedBooks.get(user).remove(title);
        inventory.put(title, inventory.get(title) + 1);

        if (waitingList.containsKey(title) && !waitingList.get(title).isEmpty()) {
            borrowBook(title, waitingList.get(title).poll());
        }
    }

    public List<String> getBorrowedBooks(String user) {
        if (!borrowedBooks.containsKey(user)) return new ArrayList<>();
        return borrowedBooks.get(user);
    }

    public Queue<String> getWaitingList(String title) {
        if (!waitingList.containsKey(title)) return new LinkedList<>();
        return waitingList.get(title);
    }



    class BookNotFoundException extends Exception {
        public BookNotFoundException(String msg) {super(msg);}
    }
    class UserNotFoundException extends Exception {
        public UserNotFoundException(String msg) {super(msg);}
    }
    class DuplicateWaitlistEntryException extends Exception {
        public DuplicateWaitlistEntryException(String msg) {super(msg);}
    }

}