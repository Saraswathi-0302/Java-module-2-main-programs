package Abstraction2;

public class Pentagon implements Shape
{
  @Override
  public void color()
  {
	  System.out.println("Pentagon is red color");
  }
  @Override
  public void side()
  {
	  System.out.println("Pentagon is having 5 sides");
  }
}
