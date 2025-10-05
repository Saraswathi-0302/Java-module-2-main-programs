package MethodOverriding2;

public class MainOfInstagram
{
  public static void main(String[] args)
  {
	    
	    //Creating an InstagramV1 object creation statement
	   
	    InstagramV1 insta1=new InstagramV1();
	    insta1.login();
	    insta1.reels();
	    insta1.sharepost();
	    insta1.message();
	    insta1.like();
	    insta1.logout();
		System.out.println("------------");
		
		
		//Creating an InstagramV2 object creation statement
		
		 InstagramV2 insta2=new InstagramV2();
		 insta2.login();
		 insta2.reels();
		 insta2.sharepost();
		 insta2.message();
		 insta2.like();
		 insta2.logout();
  }
}
