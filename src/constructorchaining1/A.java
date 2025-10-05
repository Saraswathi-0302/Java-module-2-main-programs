package constructorchaining1;
//Using this() method

public class A
{
   public A()
   {
	   System.out.println("Hi!!");
   }
   public A(int x, double y) 
   {
	   //here this was used for constructor chaining to refer a current objext
	   this();
	   System.out.println("Hello!!");
	   System.out.println(x);
	   System.out.println(y);
   }
   public A(char x)
   {
	   //here this was used for constructor chaining to refer a current objext
	   this();
	   System.out.println("Hey");
	   System.out.println(x);
   }
}
