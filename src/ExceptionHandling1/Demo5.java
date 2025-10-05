package ExceptionHandling1;

public class Demo5 
{
   public static void main(String[] args) 
   {
	int x=10;
	int y=0;
	System.out.println("Main starts");
	try
	{
		System.out.println("Try starts");
		System.out.println(x/y);//Exception Line
		System.out.println("Try ends");//Unreachable
	}
	catch(ArithmeticException a1)
	{
		System.out.println("Catch starts");
		System.out.println("AE Handled!!");
		System.out.println("catch ends");
	}
	System.out.println("Main ends");
   }
}
