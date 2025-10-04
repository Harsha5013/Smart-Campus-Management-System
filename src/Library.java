import java.util.LinkedList;
import java.util.Queue;

class Library {
    private Queue<String> books = new LinkedList<>();

    public void addBook(String book) {
        books.offer(book);
    }

    public void issueBook() {
        if(!books.isEmpty()) {
            System.out.println("Issued: " + books.poll());
        } else {
            System.out.println("No books available.");
        }
    }
}
