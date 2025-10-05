package Abstraction1;
import java.util.Scanner;
public class MainClass
{
  public static void main(String[] args)
  {
       Scanner scn=new Scanner(System.in);
  
       BankFactory b1=new BankFactory();
       System.out.println("1.Hdfc\n2.Indian\n3.Icici\n4.Idfc");
       System.out.println("Please Make a choice:");
       int choice=scn.nextInt();
       switch(choice)
       {
           case 1:b1.get(new HdfcBank());
                   break;
           case 2:b1.get(new IndianBank());
                   break; 
           case 3:b1.get(new IciciBank());
                   break;
           case 4:b1.get(new IdfcBank());
                   break;
           default:System.out.println("Invalid choice");
           
       }
  }
}
