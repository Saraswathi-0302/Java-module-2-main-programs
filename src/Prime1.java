
//Write a program for the given number is prime number or not

import java.util.Scanner;

public class Prime1
{
	
    public static void main(String[] args)
	  {
    	//Creating the Scanner class object to take the input from the user
    	Scanner scn=new Scanner(System.in);
    	System.out.println("Enter a number:");
    	int num=scn.nextInt();
    	
    	// I used the direct value to check the prime number (This is optional)
    	// int num=11;
    	
    	//Creating a variable to count the factors of the given number
		 int count=0;
		 
		 //Using for loop to check the prime number
		 for(int i=1;i<=num;i++)
		 {
			 //Using if condition to check the prime number
		    if(num % i==0)
			{
			  count++;//Incrementing the count variable
			}
	     }
		 
		 System.out.println("Num="+num);//Printing the given number
		 System.out.println("Count="+count);//Printing the count variable
		 
		 //The prime number is the number which has only two factors 1 and the number itself
		 if(count==2)
		 {
		   System.out.println("The given number is a prime");
		 }
		 else
		 {
		   System.out.println("The Given number is not a prime");
		 }
		scn.close(); 
	}
}
		   
		 
		 
		 
		   

