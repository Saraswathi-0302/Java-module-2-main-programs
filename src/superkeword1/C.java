package superkeword1;

public class C extends B
{
   int x=1000;
   int y=2000;
   
   public void display(int x,int y)
   {
	   System.out.println(x);
	   System.out.println(y);
	   System.out.println(this.x);
	   System.out.println(this.y);
	   System.out.println(super.x);
	   System.out.println(super.y);
   }
}
