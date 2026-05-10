/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basicjava;

import java.lang.*;

public class Book
{
	private String isbn;
	private String bookTitle;
	private double price;
	private String authorName;
	private int availableQuantity;

	public Book()	
	{
		System.out.println("Empty Book");
	}
	
	public Book(String isbn, String bookTitle, String authorName, double price, int availableQuantity)
	{
		System.out.println("Book Details:");
		this.isbn=isbn;
		this.bookTitle=bookTitle;
		this.authorName=authorName;
		this.price=price;
		this.availableQuantity=availableQuantity;
	}
	


	public void setIsbn(String isbn)
	{
		this.isbn=isbn;
	}
	public void setBookTitle(String bookTitle)
	{
		this.bookTitle=bookTitle;
	}
	public void setAuthorName(String authorName)
	{
		this.authorName=authorName;

	}
	public void setPrice(double price)
	{
		this.price=price;
	}
	public void setAvaiableQuantity(int availableQuantity)
	{
		this.availableQuantity=availableQuantity;
	}
	
	public String getIsbn()
	{
		return isbn;
	}
	public String getBookTitle( )
	{
		return bookTitle;
	}
	public String getAuthorName( )
	{
		return authorName;
	}
	public double getPrice( )
	{
		return price;
	}
	public int getAvailableQuantity( )
	{
		return availableQuantity;
	}
	
	
	public void addQuantity(int amount)
	{
		this.availableQuantity = availableQuantity+amount;
	}
	
	public void sellQuantity(int amount)
	{
		this.availableQuantity = availableQuantity-amount;
	}
	
	public void showDetails( )
	{
		System.out.println("Isbn="+getIsbn());
		System.out.println("Book Title="+getBookTitle());
		System.out.println("Author Name="+getAuthorName());
		System.out.println("Price="+getPrice());
		System.out.println("Available Quantity="+getAvailableQuantity()+"\n");
	}
	
	
}
