package constructorchaining3;

public class Sample extends Demo
{
   public Sample(int a,int b)
   {
	   super('Q',100);
	   System.out.println("Hi Sample!!");
	   System.out.println(a);
	   System.out.println(b);
   }
   public Sample()
   {
	   this(10,20);
	   System.out.println("Hey Sample!!");
   }
}
