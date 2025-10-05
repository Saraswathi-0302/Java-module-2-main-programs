package Abstraction2;

public class Help
{
   public void get(Shape s)
   {
	   if(s instanceof Triangle)
	   {
		   Triangle t1=(Triangle)s;
		   t1.color();
		   t1.side();
	   }
	   else if(s instanceof Pentagon)
	   {
		   Pentagon p1=(Pentagon)s;
		   p1.color();
		   p1.side();
	   }
	   else
	   {
		 Hexagon h1=(Hexagon)s;
		 h1.color();
		 h1.side();
	   }
   }
}
