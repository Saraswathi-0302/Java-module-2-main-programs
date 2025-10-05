package ExceptionHandling2;

// b) Exception handled by the "Programmer"
public class B
{
  public static void main(String[] args) 
  {
	int x=10;
	int y=0;
	System.out.println("Hi main");
	try
	{
		System.out.println(x/y);
	}
	catch(ArithmeticException a1)
	{
		System.out.println(a1.getMessage());
	}
	System.out.println("Bye main");
  }
}
