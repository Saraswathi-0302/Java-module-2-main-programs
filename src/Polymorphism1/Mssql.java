package Polymorphism1;

public class Mssql implements Database
{
	@Override
	public void connect() 
	{
		System.out.println("mssql database is connected");	
	}

	@Override
	public void disconnect() 
	{
		System.out.println("mssql database is disconnected");	
	}
}
