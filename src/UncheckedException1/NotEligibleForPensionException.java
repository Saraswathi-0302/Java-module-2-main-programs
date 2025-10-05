package UncheckedException1;

public class NotEligibleForPensionException extends RuntimeException
{
  @Override
  public String getMessage()
  {
	  return "Non eligible for pension";
  }
}
