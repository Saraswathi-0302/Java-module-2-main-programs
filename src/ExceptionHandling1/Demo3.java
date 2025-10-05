package ExceptionHandling1;

public class Demo3 
{
	public static void main(String[] args)
	   {
		   String s="WELCOME";
		   System.out.println("Hi Main");
		   try
		   {
			   System.out.println(s.charAt(7));
		   }
		   catch(StringIndexOutOfBoundsException e1)
		   {
			   System.out.println("SIOOBE handled!!");
		   }
		   System.out.println("Bye Main");
	   }
}
