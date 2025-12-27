// 1.
// Create a class to represent the ATM machine.
// 2. Design the user interface for the ATM, including options such as withdrawing, depositing, and
// checking the balance.
// 3. Implement methods for each option, such as withdraw(amount), deposit(amount), and
// checkBalance().
// 4. Create a class to represent the user's bank account, which stores the account balance.
// 5. Connect the ATM class with the user's bank account class to access and modify the account
// balance.
// 6. Validate user input to ensure it is within acceptable limits (e.g., sufficient balance for withdrawals).
// 7. Display appropriate messages to the user based on their chosen options and the success or failure
// of their transactions



import java.util.Scanner;

class ATMMachine
{
	int balance = 0;
	public void withdraw(double amount)
	{
		if(balance-amount<0)
		{
			System.out.println("U have not enough balance for withdraw money :");
		}
		else
		{
			balance -= amount;
			System.out.println("Successfully withdrawed !!!!");
		}
		
	}
	public void deposit(double amount)
	{
		balance += amount;
		System.out.println("Successfully Deposited !!!!");
	}
	public void checkBalance()
	{
		System.out.println("Balance : "+balance );
	}
}


class UserBankAccount
{
	
	ATMMachine ATM_machine;
	int choice;
	double amount;
	public UserBankAccount(int choice,ATMMachine ATM_machine)
	{
		this.choice = choice;
		this.ATM_machine = ATM_machine;
	}
	public UserBankAccount(int choice,double amount,ATMMachine ATM_machine)
	{
		this.choice = choice;
		this.amount = amount;
		this.ATM_machine = ATM_machine;
	}

	public void methodCalling()
	{
		if(choice == 1)
		{
			ATM_machine.withdraw(amount);
		}
		else if(choice == 2)
		{	
			ATM_machine.deposit(amount);
		}
		else if(choice == 3)
		{
			ATM_machine.checkBalance();
		}
	}
	

}
public class Task3
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		ATMMachine ATM_machine = new ATMMachine();
		while(true)
		{
			System.out.println("Enter 1 for withdraw ");
			System.out.println("Enter 2 for deposit ");
			System.out.println("Enter 3 for checkBalance ");
			System.out.println("Enter 4 for stoped ");

			int choice = sc.nextInt();
			UserBankAccount userBankAccount;

			double amount;
			if(choice == 1)
			{
				System.out.println("Enter amount for withdraw : ");
				amount = sc.nextInt();
				userBankAccount = new UserBankAccount(choice,amount,ATM_machine);
				userBankAccount.methodCalling();
			}
			else if(choice == 2)
			{
				System.out.println("Enter amount for deposit : ");
				amount = sc.nextInt();
				userBankAccount = new UserBankAccount(choice,amount,ATM_machine);
				userBankAccount.methodCalling();
			}
			else if(choice == 3)
			{
				userBankAccount = new UserBankAccount(choice,ATM_machine);
				userBankAccount.methodCalling();
			}
			else if(choice == 4)
			{
				return;
			}
		} 
	}
}