package Abstraction1;

public class IdfcBank implements Bank
{
	@Override
	  public void amount()
	  {
		  System.out.println("Idfc Bank Will Offer Loan Of Amount 15L");
	  }
	  
	  @Override
	  public void roi()
	  {
		System.out.println("Idfc Bank ROI is 17.8k");
	  }
	  @Override
	  public void tenure()
	  {
		  System.out.println("Idfc Bank Tenure is 7.5 Years");
	  }

}
