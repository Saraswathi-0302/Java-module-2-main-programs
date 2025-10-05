package Abstraction2;

public class Triangle implements Shape
{
   @Override
   public void color()
   {
	   System.out.println("Triangle is green color");
   }
   @Override
   public void side()
   {
	   System.out.println("Triangle is having 3 sides");
   }
}
