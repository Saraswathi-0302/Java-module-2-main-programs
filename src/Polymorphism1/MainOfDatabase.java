package Polymorphism1;
import java.util.Scanner;
public class MainOfDatabase 
{
	  public static void main(String[] args) 
	   {
		  Scanner scn = new Scanner(System.in);
		  System.out.println("make a choice");
		  System.out.println("1.oracle\n2.mysql\n3.mssql\n4.db2");
		  System.out.println("please a choice");
		  int choice =scn.nextInt();
		  switch(choice)
		  {
		  case 1: Oracle o1=new Oracle();
		          o1.connect();
		          o1.disconnect();
		          break;
		  case 2: Mysql my=new Mysql();
	              my.connect();
	              my.disconnect();
	              break;
	      case 3: Mssql ms=new Mssql();
	              ms.connect();
	              ms.disconnect();
	              break;
	      case 4: db2 db=new db2();
	              db.connect();
	              db.disconnect();
	              break;
	      default:System.out.println("invalid choice");
		  }
	  } 
}

