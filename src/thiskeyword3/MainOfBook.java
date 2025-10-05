package thiskeyword3;

public class MainOfBook 
{

	public static void main(String[] args)
	
	{
				 //creating an Book b1,b2,b3,b4,b5 object creation statement
				
				  Book b1 = new Book("Atomic Habits",600,500,"James Clear");
			  	
				  Book b2 = new Book("Ikigai",400,300,"Hectar Garcia");
				  
				  Book b3 = new Book("Power of subconcious Mind",400,600,"Joseph Murphy");
				
				  Book b4 = new Book("You Can Win",550,400,"shiv Khera");
				  
				  Book b5 = new Book("The Secret",700,350,"Rohnda Byrne ");
				
				
				
				 //Printing the given statement in table format ,so using \t for 1 tab space 
				
				  System.out.println("Name\t\t Price\t\t Nop\t\t author");
				
				  System.out.println("----------------------------------------------------------");
				  
				  System.out.println(b1.name+"\t\t"+b1.price+"\t\t"+b1.nop+"\t\t"+b1.author);
				  
				  System.out.println(b2.name+"\t\t"+b2.price+"\t\t"+b2.nop+"\t\t"+b2.author);
				  
				  System.out.println(b3.name+"\t\t"+b3.price+"\t\t"+b3.nop+"\t\t"+b3.author);
				  
				  System.out.println(b4.name+"\t\t"+b4.price+"\t\t"+b4.nop+"\t\t"+b4.author);
				  
				  System.out.println(b5.name+"\t\t"+b5.price+"\t\t"+b5.nop+"\t\t"+b5.author);
				  
				  
				  
				  	
			}

	
		
}

