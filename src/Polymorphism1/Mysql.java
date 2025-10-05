package Polymorphism1;

public class Mysql implements Database
{
	
	@Override
	public void connect() 
	{
		System.out.println("mysql database is connected");
	}

	@Override
	public void disconnect() 
	{
		System.out.println("mysql database is disconnected");	
	}

}
