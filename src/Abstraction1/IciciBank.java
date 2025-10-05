package Abstraction1;

public class IciciBank implements Bank 
{
	  @Override
	  public void amount()
	  {
		  System.out.println("Icici Bank Will Offer Loan Of Amount 5L");
	  }
	  
	  @Override
	  public void roi()
	  {
		System.out.println("Icici Bank ROI is 7.5k");
	  }
	  @Override
	  public void tenure()
	  {
		  System.out.println("Icici Bank Tenure is 2.5 Years");
	  }

}
