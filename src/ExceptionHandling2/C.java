package ExceptionHandling2;

//By using "throw" Keyword

// a) Exception handled by "Default Exception Handler"

public class C 
{
  public static void main(String[] args)
  {
	int x=10;
	int y=0;
	System.out.println("Hi main");
	if(y!=0)
	{
		System.out.println(x/y);
	}
	else
	{
		throw new ArithmeticException("Y can't b");
	}
  }
}
