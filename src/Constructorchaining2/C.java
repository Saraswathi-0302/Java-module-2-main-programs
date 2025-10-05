package Constructorchaining2;

public class C extends B
{
	public C(char x)
    {
    	super(10,10.1);
    	System.out.println("Hi C");
    	System.out.println(x);
    }
}
