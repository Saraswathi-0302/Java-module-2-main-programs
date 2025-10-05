package Abstraction2;

public class Hexagon implements Shape
{
   @Override
   public void color()
   {
	   System.out.println("Hexagon is blue color");
   }
   @Override
   public void side()
   {
	   System.out.println("Hexagon is having 6 sides");
   }
}
