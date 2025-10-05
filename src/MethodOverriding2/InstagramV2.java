package MethodOverriding2;

public class InstagramV2 extends InstagramV1
{
	 @Override
	 public void reels()
	  {
	    System.out.println(" 90 Sec reels Uploded...");
	  }
	 
	  @Override
	  public void sharepost()
	  {
	    System.out.println("Share post via instagram/whatsapp/gmail/twitter...");
	  }
}
