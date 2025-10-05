package Polymorphism1;

public class db2 implements Database
{
	@Override
	public void connect() 
	{
		System.out.println("db2 database is connected");
	}

	@Override
	public void disconnect() 
	{
		System.out.println("db2 database is disconnected");
	}

}
