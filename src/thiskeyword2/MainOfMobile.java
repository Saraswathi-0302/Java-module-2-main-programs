package thiskeyword2;


public class MainOfMobile
{
	public static void main(String[] args)
	{
		 //creating an Mobile m1,m2,m3,m4 object creation statement
		
		  Mobile m1=new Mobile("Galaxy 25+",40000.50,"Blue");
	  	
		  Mobile m2=new Mobile("Galaxy s25",50000.30,"Black");
		  
		  Mobile m3=new Mobile("Galaxy A16",75000.70,"Green");
		
		  Mobile m4=new Mobile("Galaxy A06",60000.80,"Red");
		
		
		
		 //Printing the given statement in table format ,so using \t for 1 tab space 
		
		  System.out.println("name\t\t price\t\t color\t\t cname");
		
		  System.out.println("----------------------------------------------------------");
		  
		  System.out.println(m1.name+"\t\t"+m1.price+"\t\t"+m1.color+"\t\t"+Mobile.brand);
		  
		  System.out.println(m2.name+"\t\t"+m2.price+"\t\t"+m2.color+"\t\t"+Mobile.brand);
		  
		  System.out.println(m3.name+"\t\t"+m3.price+"\t\t"+m4.color+"\t\t"+Mobile.brand);
		  
		  System.out.println(m4.name+"\t\t"+m4.price+"\t\t"+m1.color+"\t\t"+Mobile.brand);
		  
		  
		
	}
}
