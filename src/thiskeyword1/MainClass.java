package thiskeyword1;

public class MainClass 
{
  public static void main(String[] args)
  {
	  //creating an Employee e1,e2,e3,e4 object creation statement
	  
	  Employee e1 = new Employee("Suresh",31,500);
	  
	  Employee e2 = new Employee("Hari Singh",38,700);
	  
	  Employee e3 = new Employee("Virat khan",36,100);
	  
	  Employee e4 = new Employee("Dhoni",48,1000);
	  
	  
	  //Printing the given statement in table format ,so using \t for 1 tab space 
	  
	  System.out.println("name\t\t age\t\t salary\t\t cname");
	  System.out.println("----------------------------------------------------------");
	  
	  System.out.println(e1.name+"\t\t"+e1.age+"\t\t"+e1.salary+"\t\t"+Employee.cname);
	  
	  System.out.println(e2.name+"\t"+e2.age+"\t\t"+e2.salary+"\t\t"+Employee.cname);
	  
	  System.out.println(e3.name+"\t"+e3.age+"\t\t"+e3.salary+"\t\t"+Employee.cname);
	  
	  System.out.println(e4.name+"\t\t"+e4.age+"\t\t"+e4.salary+"\t\t"+Employee.cname);
  }
}
