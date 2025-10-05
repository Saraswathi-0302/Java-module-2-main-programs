package Abstraction1;

public class IndianBank implements Bank
{
	@Override
	  public void amount()
	  {
		  System.out.println("Indian Bank Will Offer Loan Of Amount 10L");
	  }
	  
	  @Override
	  public void roi()
	  {
		System.out.println("Indian Bank ROI is 14.5k");
	  }
	  @Override
	  public void tenure()
	  {
		  System.out.println("Indian Bank Tenure is 5 Years");
	  }


}
