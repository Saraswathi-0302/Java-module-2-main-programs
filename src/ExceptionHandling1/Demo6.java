package ExceptionHandling1;

public class Demo6
{
	public static void main(String[] args) 
	{
		int x=10;
		int y=0;
		System.out.println("Main starts");
		try
		{
			
		   Demo6 d6=(Demo6)new Object();//ClasscastException
		   System.out.println(x/y);//Ae unreachable code
		}
		catch(ArithmeticException a1)
		{
			System.out.println("AE Handled!!");
		}
		catch(ClassCastException c1) 
		{
			System.out.println("CCE Handled!!");
		}
		System.out.println("Main ends");
	}

}
