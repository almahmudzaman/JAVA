import java.lang.*;
import java.util.Scanner;

public class Food
{
	private String name;
	private String ingredients[];
	private double price;
	private float calories;
	
	public Food()
	{
		System.out.println("Empty constructor");
	}
	
	public Food (String name, String[] ingredients, double price, float calories)
	{
		this. name=name;
		this. ingredients=ingredients;
		this. price=price;
		this. calories;
	}
	
	public void setName(String name)
	{
		this. name=name;
	}
	public void setIngredients (String[] ingredients)
	{
		this. ingredients=ingredients;
	}
	public void setPrice(double price)
	{
		this. price = price;
	}
	public void setCalories (float calories) 
	{
		this. calories= calories;
	}
	
	String getName ()
	{
		return setName;
	}
	String[] getIngredients ( )
	{
		return setIngredients;
	}
	double getPrice ( )
	{
		return setPrice;
	}
	float getCalories ( )
	{
		return	setCalories;
	}
	void removeIngredient(String ingredient)
	{
		if (length.ingredients !=0)
		{
			