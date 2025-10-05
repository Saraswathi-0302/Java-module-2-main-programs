package constructorchaining3;

public class Demo
{
  public Demo()
  {
	  System.out.println("Hi Demo!!");
  }
  public Demo(double a)
  {
	  this();
	  System.out.println("Hello Demo!!");
	  System.out.println(a);
  }
  public Demo(char a,int b)
  {
	  this(10.12);
	  System.out.println("Hey Demo!!");
	  System.out.println(a);
	  System.out.println(b);
  }
}
