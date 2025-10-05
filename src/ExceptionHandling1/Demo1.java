package ExceptionHandling1;
import java.util.Scanner;
public class Demo1 
{
  public static void main(String[] args)
  {
	  Scanner scn=new Scanner(System.in);
	  System.out.println("Divided the X and y");
	  int x=scn.nextInt();
	  int y=scn.nextInt();
	  System.out.println("Hi main");
	  
	  //System.out.println(x/y);
	 /* try
	  {
	      System.out.println(x/y);
	  }
	  catch(ArithmeticException a1)
	  {
		  System.out.println("AE Handled!!");
	  }*/
	  System.out.println("Bye Main");
  }
  
}
