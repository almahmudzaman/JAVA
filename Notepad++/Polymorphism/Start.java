
public class Start {
    public static void main(String[] args) {
        StoryBook storyBook1 = new StoryBook("1234", "The Alchemist", "Paulo Coelho", 10.99, 100, "Fiction");
        StoryBook storyBook2 = new StoryBook("5678", "The Da Vinci Code", "Dan Brown", 12.99, 50, "Mystery");
        StoryBook storyBook3 = new StoryBook("9101", "The Catcher in the Rye", "J.D. Salinger", 8.99, 75, "Coming of Age");
        StoryBook storyBook4 = new StoryBook("2345", "The Great Gatsby", "F. Scott Fitzgerald", 9.99, 125, "Romance");
        StoryBook storyBook5 = new StoryBook("6789", "The Adventures of Sherlock Holmes", "Arthur Conan Doyle", 7.99, 200, "Mystery");

        TextBook textBook1 = new TextBook("4321", "Introduction to Java Programming", "Y. Daniel Liang", 45.99, 25, 101);
        TextBook textBook2 = new TextBook("8765", "Data Structures and Algorithms in Java", "Robert Lafore", 55.99, 20, 201);
        TextBook textBook3 = new TextBook("1098", "Operating System Concepts", "Abraham Silberschatz", 65.99, 15, 301);
        TextBook textBook4 = new TextBook("5432", "Computer Networks", "Andrew S. Tanenbaum", 75.99, 10, 401);
        TextBook textBook5 = new TextBook("9876", "Database System Concepts", "Abraham Silberschatz", 85.99, 5, 501);

        BookShop bookShop = new BookShop("ABC Bookstore");
        bookShop.insertBook(storyBook1);
        bookShop.insertBook(storyBook2);
        bookShop.insertBook(storyBook3);
        bookShop.insertBook(storyBook4);
        bookShop.insertBook(storyBook5);
        bookShop.insertBook(textBook1);
        bookShop.insertBook(textBook2);
        bookShop.insertBook(textBook3);
        bookShop.insertBook(textBook4);
        bookShop.insertBook(textBook5);

        bookShop.showAllBooks();
    }
}
