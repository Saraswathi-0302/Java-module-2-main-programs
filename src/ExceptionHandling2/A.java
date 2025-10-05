package ExceptionHandling2;

// Without using "throw" keyword

// a) Exception handled by "Default Exception Handler"
public class A
{
    public static void main(String[] args) 
    {
		int x=10;
		int y=0;
		System.out.println("Hi main");
		System.out.println(x/y);//ArithmeticException 
		System.out.println("Bye Main");
	}
}
