package CheckedException1;
import java.util.Scanner;
public class MainOfChecked
{
	public static void main(String[] args) throws NotEligibleForIncrementException
	{
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter a salary");
		int salary=scn.nextInt();
		System.out.println("Enter a YOE");
		int yoe=scn.nextInt();
		if(yoe>5)
		{
			salary=salary+5000;
			System.out.println("Salary is:"+salary);
		}
		else if(yoe>3 && yoe<5)
		{
			salary=salary+3000; 
			System.out.println("Salary is:"+salary);
		}
		else
		{
			
			throw new NotEligibleForIncrementException();
			
		}
	}
}
