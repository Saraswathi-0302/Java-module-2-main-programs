package Abstraction2;
import java.util.Scanner;
public class MainOfShape 
{
	public static void main(String[] args)
	{
      Scanner scn=new Scanner(System.in);
      Help h=new Help();
      System.out.println("1.Triangle\n 2.Pentagon\n 3.Hexagon");
      System.out.println("Please make a choice:");
      int choice=scn.nextInt();
      switch(choice)
      {
         case 1:h.get(new Triangle());
                break;
         case 2:h.get(new Pentagon());
                break;
         case 3:h.get(new Hexagon());
                break;
         default:System.out.println("Invalid choice");
                
      
      }
	}
}
