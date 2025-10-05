package MethodOverriding1;

public class AmazonV2 extends AmazonV1
{
	  @Override
	  public void pay()
	  {
	    System.out.println("you can pay phone/Gas/Water bills......");
	  }
	  public void music()
	  {
	    System.out.println("You can listen to music....");
	  }
	  public void prime()
	  {
	    System.out.println("You can watch movies and series");
	  }
}
