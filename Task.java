// 1. Generate a random number within a specified range, such as 1 to 100.
// 2. Prompt the user to enter their guess for the generated number.
// 3. Compare the user's guess with the generated number and provide feedback on whether the guess
// is correct, too high, or too low.
// 4. Repeat steps 2 and 3 until the user guesses the correct number.
// You can incorporate additional details as follows:
// 5. Limit the number of attempts the user has to guess the number.
// 6. Add the option for multiple rounds, allowing the user to play again.
// 7. Display the user's score, which can be based on the number of attempts taken or rounds won

import java.util.Scanner;
import java.util.InputMismatchException;
public class Task
{
	public static int random_generate()
	{	
		int randomNum = (int)(Math.random()*100)+1;
		System.out.println(randomNum);
		return randomNum;
	}


	public static int randomGuess(int random,int guess)
	{
			if(random==guess)
			{
				System.out.println("  =================== !!  You Won the game !! ====================");
				System.out.println("!!==================!! your guess Number is correct  !!================!!");
				return 1;
			}
			else
			{
				return 0;
			}
	}

	public static int checkException(Scanner sc)
	{
		int guessNum;
		while(true)
		{
			 try 
			{
				System.out.println("Enter Your guess for the generated number : ");
				guessNum = sc.nextInt();
				if(guessNum>100 || guessNum <0)
				{
					System.out.println("Marks must be between 0 and 100!");
           			continue; 
				}
				break;
			}
			 catch(InputMismatchException e)
			{
				System.out.println("Invalid Input !!");
				sc.nextLine();
			}
		}

		return guessNum;
	}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		while (true) 
		{
			int randomNum = random_generate();
			int guessNum = checkException(sc);

			while(true)
			{
				int check = randomGuess(randomNum,guessNum);
				if(check==0)
				{
					guessNum = checkException(sc);
				}
				else 
				{
					break;
				}
			}	

			System.out.println("Enter y for second round or if u want exist enter n:");
			String askForNext = sc.next();

			if(askForNext.equals("n"))
			{
				return;
			}
			else if(!askForNext.equals("y"))
			{
				System.out.println("Input Invalid!!!");
				return;
			}
		}
	}
}