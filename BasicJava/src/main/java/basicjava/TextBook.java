/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basicjava;

/**
 *
 * @author Sourav
 */
    

public class TextBook  
{
	private int standard;
	private Book book;
	public TextBook ( ) 
	{
		System.out.println("Empty TextBook");
	}
 
	public TextBook (String isbn, String bookTitle, String authorName, double price, int availableQuantity, int standard) 
	{
		book = new book(isbn, bookTitle, authorName, price, availableQuantity);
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

	public void setStandard(String standard)
	{
		standard=standard;
	}

    Object getIsbn() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void showInfo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

