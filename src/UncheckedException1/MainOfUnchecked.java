package UncheckedException1;
import java.util.Scanner;
public class MainOfUnchecked 
{
	public static void main(String[] args)
	{

		Scanner scn=new Scanner(System.in);
		System.out.println("Enter a age");
		int age=scn.nextInt();
		if(age>60)
		{
			System.out.println("Eligible for pension of 20,000 rupees");
		}
		else if(age>51 && age<60)
		{
			System.out.println("Eligible for pension of 10,000 rupees");
		}
		else if(age>41 && age<50)
		{
			System.out.println("Eligible for pension of 5000 rupees");
		}
		else
		{
			try
			{
				throw new NotEligibleForPensionException();
			}
			catch(NotEligibleForPensionException p1)
			{
				System.out.println(p1.getMessage());
			}
		}
	}
}
