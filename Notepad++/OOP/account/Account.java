/*import java.lang.*;

public class Account
{
	private int accountNumber;
	private String accountHolderName;
	private double balance;
	
	public Account()
	{
		System.out.println("Empty Account");
	}
	public Account(int accountNumber, String accountHolderName, double balance)
	{
		System.out.println("Para Account");
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	
	public void setAccountNumber(int accountNumber)
	{
		this.accountNumber = accountNumber;
	}
	public void setAccountHolderName(String accountHolderName)
	{
		this.accountHolderName = accountHolderName;
	}
	public void setBalance(double balance)
	{
		this.balance = balance;
	}
	public int getAccountNumber(){return accountNumber;}
	public String getAccountHolderName(){return accountHolderName;}
	public double getBalance(){return balance;}
	
	public void sendmoney(Account a, double amount)
	{
		this.balance = balance-amount;
		a.balance = balance+amount;
	}
	
	public void showDetails()
	{
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Account Holder Name: "+accountHolderName);
		System.out.println("Balance: "+balance);
	}
}*/
import java.lang.*;

public class Account{
	private int accountNumber;
	private String accountHolderName;
	private double balance;
	
	public Account()
	{
		System.out.println("Empty Account");
	}
	
	public Account(int accountNumber, String accountHolderName, double balance)
	{
		System.out.println("Account Details:");
		this.accountNumber=accountNumber;
		this.accountHolderName=accountHolderName;
		this.balance=balance;
	}
	public void setAccountNumber(int an)
	{
		this.accountNumber=an;
	}
	void setAccountHolderName(String ahn)
	{
		this.accountHolderName=ahn;
	}
	void setBalance(double b)
	{
		this.balance=b;
	}
	public int getAccountNumber()
	{
		return accountNumber;
	}
	public String getAccountHolderName()
	{
		return accountHolderName;
	}
	public double getBalance()
	{
		return balance;
	}
	
	public void sendmoney(double amount, Account a)
	{
		this.balance=balance-amount;
		a.balance=balance+amount;
	}
	public void showDetails( )
	{
		System.out.println("Account Number="+getAccountNumber());
		System.out.println("Account Holder Name="+getAccountHolderName());
		System.out.println("Balance="+getBalance());

	}
}