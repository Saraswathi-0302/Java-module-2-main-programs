package ExceptionHandling1;


public class Demo2
{
	public static void main(String[] args)
	  {
		  System.out.println("Program starts");
		  
		  Object obj=new Demo2();//Upcasting
		  
		  Demo2 d2=(Demo2) obj;//Downcasting after upcasting
		  
		  try
		  {
			  Demo2 d22=(Demo2)new Object();//Downcasting directly
		  }
		  catch(ClassCastException c1)
		  {
			System.out.println("CCE Handled!!"); 
		  }
		  System.out.println("Program ends");
		  
	  }
}
