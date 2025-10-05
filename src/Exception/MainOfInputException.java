package Exception;
import java.util.InputMismatchException;
import java.util.Scanner;
public class MainOfInputException 
{
	public static void main(String[] args)
	{
		Scanner scn=new Scanner(System.in);
		System.out.println("enter a int value");
		System.out.println("Hi Welcome to my integer world!!");
		try
		{
			int a=scn.nextInt();
		}
		catch(InputMismatchException i1)
		{
			System.out.println("InputMismatchexception Handled!!");
		}
		System.out.println("Sorry bye bye to my integer world!!");


	}
}
