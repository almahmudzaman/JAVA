import java.lang.*;

public class TextBook extends Book
{
	private int standard;
	private Book book;
	public TextBook ( ) 
	{
		System.out.println("Empty TextBook");
	}
 
	public TextBook (String isbn, String bookTitle, String authorName, double price, int availableQuantity, int standard) 
	{
		book = new Book(isbn, bookTitle, authorName, price, availableQuantity);
		this.standard = standard;
	}

	public Book getBook() 
	{
		return book;
	}

	public void setBook(Book book)
	{
		this.book = book;
	}

	public int getStandard() 
	{
		return standard;
	}

	public void setStandard(int standard)
	{
		this.standard = standard;
	}
}
