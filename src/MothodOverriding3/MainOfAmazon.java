package MothodOverriding3;

public class MainOfAmazon 
{
	public static void main(String[] args)
	{
	   //Creating an AmazonV1 object creation statement

	   AmazonV1 a1=new AmazonV1();
	   a1.login();
	   a1.pay();
	   a1.shop();
	   a1.logout();
	   System.out.println("------------");
	   
	
	   //Creating an AmazonV2 object creation statement
	
	   AmazonV2 a2=new AmazonV2();
	   a2.login();
	   a2.pay();
	   a2.shop();
	   a2.music();
	   a2.prime();
	   a2.logout();
	}
	
}
	
