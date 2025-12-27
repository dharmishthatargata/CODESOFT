// Currency Selection: Allow the user to choose the base currency and the target
// currency.
// Currency Rates: Fetch real-time exchange rates from a reliable API.
// Amount Input: Take input from the user for the amount they want to convert.
// Currency Conversion: Convert the input amount from the base currency to the
// target currency using the fetched exchange rate.
// Display Result: Show the converted amount and the target currency symbol
// to the user
import java.util.Scanner;
public class Task4
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = 15;
		String[] CurrencyList = {
									"INR",  // Indian Rupee
    					    		"USD",  // US Dollar
   	 								"EUR",  // Euro
   									"GBP",  // British Pound
    								"JPY",  // Japanese Yen
    								"AUD",  // Australian Dollar
   									"CAD",  // Canadian Dollar
    								"CHF",  // Swiss Franc
    								"CNY",  // Chinese Yuan
    								"SGD",  // Singapore Dollar
    								"NZD",  // New Zealand Dollar
    								"HKD",  // Hong Kong Dollar
    								"AED",  // UAE Dirham
    								"SAR",  // Saudi Riyal
    								"ZAR"   // South African Rand
    					  		};

    	double[] rate = {	83.00,   // INR
   				 		  	1.00,    // USD
    			 		  	0.92,    // EUR
    			 			0.79,    // GBP
    			 			148.50,  // JPY
    			 			1.52,    // AUD
    			 			1.36,    // CAD
    			 			0.88,    // CHF
    			 			7.20,    // CNY
    			 			1.35,    // SGD
    			 			1.63,    // NZD
    			 			7.82,    // HKD
    			 			3.67,    // AED
    			 			3.75,    // SAR
    			 			18.60    // ZAR
    			 		};
    		

    	System.out.println("================== BaseCurrencyList ==================");

    	for(int i=0;i<n;i++)
    	{
    		System.out.println(i +". "+ CurrencyList[i]);
    	}

    	System.out.println("Enter the BaseCurrecy Name : ");
    	String base = sc.nextLine();
    	// sc.nextLine();
    	System.out.println("Enter the BaseCurrecy baseAmmount : ");
    	double baseAmmount  = sc.nextDouble();
    	sc.nextLine();
    	System.out.println("Enter the TargetCurrency Name : ");
    	String target = sc.nextLine();
    	
    	// System.out.println("Enter the TargetCurrency targetAmmount : ");
    	// double targetAmmount = sc.nextDouble();

    	double amount = 0;
    	int baseIndex=0,targetIndex=0;
    	for(int i=0;i<n;i++)
    	{
    		if(base.equals(CurrencyList[i]))
    		{
    			baseIndex = i;
    		}
    		if(target.equals(CurrencyList[i]))
    		{
    			targetIndex = i;
    		}
    	}

    	amount  =  (baseAmmount/rate[baseIndex]) * rate[targetIndex];
    	System.out.println("The "+ base +" is converted into "+ target +" is : " + amount);
	}
}