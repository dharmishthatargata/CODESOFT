// Input: Take marks obtained (out of 100) in each subject.
// Calculate Total Marks: Sum up the marks obtained in all subjects.
// Calculate Average Percentage: Divide the total marks by the total number of subjects to get the
// average percentage.
// Grade Calculation: Assign grades based on the average percentage achieved.
// Display Results: Show the total marks, average percentage, and the corresponding grade to the user


import java.util.Scanner;
import java.util.InputMismatchException;

class InvalidSubNameException extends Exception
{
	public InvalidSubNameException(String msg)
	{
		super(msg);
	}
}
public class Task2
{
	public static void SubNameValidate(String subject) throws InvalidSubNameException
	{
		 if(!subject.matches("[a-zA-Z][a-zA-Z0-9 \\-]*"))
		{
				throw new InvalidSubNameException("Invalid subject Name formate !!");
		}
	}


	public static double Sum(int[] mark,int size)
	{
		int sum = 0;
		for(int i=0;i<size;i++)
		{
			sum+=mark[i];
		}

		return sum;
	}


	public static double Percentage(double sum,int n)
	{
		return sum/n;
	}


	public static String grade(double percentage)
	{
		String grade = "";
		if(percentage>=90)
		{
			return grade = "A++";
		}
		else if(percentage<90 && percentage>=80)
		{
			return grade = "A+";
		}
		else if(percentage<80 && percentage>=70)
		{
			return grade = "A";
		}
		else if(percentage<70 && percentage>=60)
		{
			return grade = "B+";
		}
		else if(percentage<60 && percentage>=50)
		{
			return grade = "B";
		}
		else if(percentage<50 && percentage>=40)
		{
			return grade = "C";
		}
		else if(percentage<40 && percentage>=33)
		{
			return grade = "D";
		}
		else {
			return grade = "F";
		}
	}



	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num of sub : ");
		int numOfSub = sc.nextInt();
		sc.nextLine(); 

		String[] subject = new String[numOfSub];


		for(int i=0;i<numOfSub;i++)
		{
			while(true)
			{
			     try
				{
					System.out.println("Enter name of sub" +(i+1));
					subject[i] = sc.nextLine();
					SubNameValidate(subject[i]);
					break;	
				}

				catch(InvalidSubNameException e)
				{
					System.out.println(e.getMessage());
					System.out.println("Please enter again.\n");
				}

			}	
		}

		int[] marks = new int[numOfSub];
		for(int i=0;i<numOfSub;i++)
		{
			while(true)
			{
				try
				{
					System.out.println("Enter marks of "+subject[i]);
					marks[i] = sc.nextInt();

				 	 if(marks[i]>100 || marks[i]<0)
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
		}

		double total_sum = Sum(marks,numOfSub);
		double percentage = Percentage(total_sum,numOfSub);
		String grade = grade(percentage);

		for(int i=0;i<numOfSub;i++)
		{
			if(marks[i]>=33)
			{
				grade = "F";
				total_sum = 0;
				percentage =
			}
		}
		System.out.println("============ RESULT ============");
		System.out.println("Total Sum : "+total_sum);
		System.out.println("percentage : "+percentage);
		System.out.println("Grade : "+grade);
		System.out.println("================================");

	}	
}