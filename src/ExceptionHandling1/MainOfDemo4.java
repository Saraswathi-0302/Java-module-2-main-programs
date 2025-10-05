package ExceptionHandling1;

public class MainOfDemo4
{
	 public static void main(String[] args)
	   {
		   System.out.println("Main Starts");
		   Demo4 d4=null;
		   try
		   {
			   System.out.println(d4.x);
			   System.out.println(d4.y);
		   }
		   catch(NullPointerException n1)
		   {
			   System.out.println("NPE Handled!!");
		   }
		   System.out.println("Main Ends");
	   }
}
