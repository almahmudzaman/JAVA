/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basicjava;

import java.lang.*;

public class StoryBook 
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

    void showInfo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object setIsbn() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
