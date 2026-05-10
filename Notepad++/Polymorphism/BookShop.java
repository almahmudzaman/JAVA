
public class BookShop {
    private String name;
    Book[] books = new Book[100];
    private int bookCount = 0;

    public BookShop() {}

    public BookShop(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean insertBook(Book b) {
        if (bookCount < 100) {
            books[bookCount++] = b;
            return true;
        }
        return false;
    }

    public boolean removeBook(Book b) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i] == b) {
                for (int j = i; j < bookCount - 1; j++) {
                    books[j] = books[j + 1];
                }
                bookCount--;
                return true;
            }
        }
        return false;
    }

    public void showAllBooks() {
        for (int i = 0; i < bookCount; i++) {
            books[i].showDetails();
        }
    }

    public Book searchBook(String isbn) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                return books[i];
            }
        }
        return null;
    }
}
