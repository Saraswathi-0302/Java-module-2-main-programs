package MothodOverriding3;

public class AmazonV2 extends AmazonV1
{
	@Override
	public  void pay()
	{
	  System.out.println("You can pay phone/gas/water bill....");
	}
	
	public void music()
	{
		System.out.println("you can listen to music....");
	}
	
	public void prime()
	{
		System.out.println("You can watch movies and series....");
	}
}
