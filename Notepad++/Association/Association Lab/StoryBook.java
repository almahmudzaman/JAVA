import java.lang.*;

public class StoryBook extends Book
{
	private String category;
	private Book book;
	public StoryBook( ) 
	{
		System.out.println("Empty Book");
	}
 
	public StoryBook(String isbn, String bookTitle, String authorName, double price, int availableQuantity, String category) 
	{
		book = new Book(isbn, bookTitle, authorName, price, availableQuantity);
		this.category = category;
	}

	public Book getBook() 
	{
		return book;
	}

	public void setBook(Book book)
	{
		this.book = book;
	}

	public String getCategory() 
	{
		return category;
	}

	public void setCategory(String category)
	{
		this.category = category;
	}
}
