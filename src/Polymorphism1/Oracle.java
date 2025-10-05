package Polymorphism1;

public class Oracle implements Database
{
	@Override
	public void connect() 
	{
	   System.out.println("oracle database is connected");
	}

	@Override
	public void disconnect() 
	{
		System.out.println("oracle database is disconnected");
	}
}
