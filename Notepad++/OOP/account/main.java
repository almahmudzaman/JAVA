import java.lang.*;

public class main
{
	public static void main(String args[])
	{
		Account a1 = new Account();
		a1.setAccountNumber(11111111);
		a1.setAccountHolderName("OOP1 G");
		a1.setBalance(4000.0);
		
		
		System.out.println("Account Number: "+a1.getAccountNumber());
		System.out.println("Account Holder Name: "+a1.getAccountHolderName());
		System.out.println("Balance: "+a1.getBalance());
		
		Account a2 = new Account(22222222, "OOP1 C", 3500.0);
		a2.showDetails();
		a1.sendmoney( 500.0, a2);
		System.out.println("Balance: "+a1.getBalance());
		System.out.println("Balance: "+a2.getBalance());
		
		
	}
}





/*import java.lang.*;

public class main{
	public static void main(String[] args)
	{	
		Account a1= new Account(45875,"Rony",14000.00);
		a1.showDetails();
		
		Account a2 = new Account();
		a2.setAccountNumber(45774);
		a2.setAccountHolderName("Jony");
		a2.setBalance(100000.32);
		
		System.out.println("Account Number="+a2.getAccountNumber());
		System.out.println("Account Holder Name="+a2.getAccountHolderName());
		System.out.println("Balance="+a2.getBalance());
		
		a1.sendmoney( 500.0,a2);
		System.out.println("Balance: "+a1.getBalance());
		System.out.println("Balance: "+a2.getBalance());

	}
}
*/