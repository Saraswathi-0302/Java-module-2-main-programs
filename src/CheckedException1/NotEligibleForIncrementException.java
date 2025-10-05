package CheckedException1;

public class NotEligibleForIncrementException extends Exception
{
  @Override
  public String getMessage()
  {
	return "Come to me when your salary and yoe is not perfect!";
  }
}
