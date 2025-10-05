package ExceptionHandling1;

public class Demo7
{
  public static void main(String[] args)
  {
	int x=10;
	int y=0;
	System.out.println("Main starts");
	try
	{
	  System.out.println(x/y);//ArithmeticException
	}
	catch(ArithmeticException a1)
	{
	  System.out.println("AE Handled!!");
	}
	try
	{
	  Demo7 d7=(Demo7)new Object();//ClassCastException
	}
	catch(ClassCastException c1)
	{
		System.out.println("CCE Handled!!");
	}
	System.out.println("Main ends");
  }
}
