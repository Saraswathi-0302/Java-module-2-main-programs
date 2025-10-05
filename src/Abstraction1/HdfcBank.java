package Abstraction1;

public class HdfcBank implements Bank
{
  @Override
  public void amount()
  {
	  System.out.println("Hdfc Bank Will Offer Loan Of Amount 20L");
  }
  
  @Override
  public void roi()
  {
	System.out.println("Hdfc Bank ROI is 25.5k");
  }
  @Override
  public void tenure()
  {
	  System.out.println("Hdfc Bank Tenure is 10 Years");
  }


}
