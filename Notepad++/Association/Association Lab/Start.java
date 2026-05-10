
public class Start {
  public static void main(String[] args) {
    TextBook tb1 = new TextBook("978-0-13-516630-7", "Java: How to Program", "Paul Deitel", 100.0, 10, "Computer Science", 10);
    TextBook tb2 = new TextBook("978-0-07-338309-5", "Discrete Mathematics and Its Applications", "Kenneth Rosen", 120.0, 8, "Mathematics", 7);
    TextBook tb3 = new TextBook("978-0-13-397074-6", "Artificial Intelligence: A Modern Approach", "Stuart Russell", 150.0, 5, "Computer Science", 4);
    TextBook tb4 = new TextBook("978-0-19-878860-7", "A Brief History of Time", "Stephen Hawking", 80.0, 12, "Physics", 9);
    TextBook tb5 = new TextBook("978-0-13-110362-7", "The C Programming Language", "Brian Kernighan", 60.0, 15, "Computer Science", 6);
    StoryBook sb1 = new StoryBook("978-0-545-01022-1", "The Hunger Games", "Suzanne Collins", 50.0, 20, "Science Fiction");
    StoryBook sb2 = new StoryBook("978-0-7475-3269-9", "Harry Potter and the Philosopher's Stone", "J.K. Rowling", 40.0, 25, "Fantasy");
    StoryBook sb3 = new StoryBook("978-0-141-32538-7", "The Lord of the Rings: The Fellowship of the Ring", "J.R.R. Tolkien", 70.0, 18, "Fantasy");
    StoryBook sb4 = new StoryBook("978-0-385-61257-5", "The Da Vinci Code", "Dan Brown", 45.0, 22, "Thriller");
    StoryBook sb5 = new StoryBook("978-0-14-143960-0", "Pride and Prejudice", "Jane Austen", 30.0, 30, "Romance");
    BookShop bs = new BookShop("Book Worm");
    bs.insertTextBook(tb1);
    bs.insertTextBook(tb2);
    bs.insertTextBook(tb3);
    bs.insertTextBook(tb4);
    bs.insertTextBook(tb5);
    bs.insertStoryBook(sb1);
    bs.insertStoryBook(sb2);
    bs.insertStoryBook(sb3);
    bs.insertStoryBook(sb4);
    bs.insertStoryBook(sb5);
    System.out.println("The name of the book shop is: " + bs.getName());
    System.out.println("The text books in the book shop are:");
    bs.showAllTextBooks();
    System.out.println("The story books in the book shop are:");
    bs.showAllStoryBooks();
    TextBook tb = bs.searchTextBook("978-0-13-516630-7");
    StoryBook sb = bs.searchStoryBook("978-0-545-01022-1");
    System.out.println("The text book found by isbn is:");
    tb.showInfo();
    System.out.println("The story book found by isbn is:");
    sb.showInfo();
    bs.removeTextBook(tb);
    bs.removeStoryBook(sb);
    System.out.println("The updated text books in the book shop are:");
    bs.showAllTextBooks();
    System.out.println("The updated story books in the book shop are:");
    bs.showAllStoryBooks();
  }
}
