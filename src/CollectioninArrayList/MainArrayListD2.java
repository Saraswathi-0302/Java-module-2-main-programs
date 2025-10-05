package CollectioninArrayList;
import java.util.ArrayList;
public class MainArrayListD2
{
  public static void main(String[] args)
  {
	  
	//Creating an ArrayList 1 to insert  duplicate elements
	ArrayList list1 = new ArrayList();
	list1.add("java");
	list1.add("java");
	list1.add("java");
	System.out.println(list1);
	
	
	//Creating an ArrayList 2 to insert  null elements
	ArrayList list2 = new ArrayList();
	
	list1.add(null);
	list1.add(null);
	list1.add(null);
	System.out.println(list2);
	
	
	//Creating an another ArrayList and to store the ArrayList1 & ArrayList2 elements
	
	ArrayList list3 = new ArrayList();
	list3.addAll(list2);
	list3.addAll(list1);
	System.out.println(list3);
	
	
	
	//Clear all the elements
	
	System.out.println("Clear all the elements");
	list3.clear();
	System.out.println(list3);
	
	
	//Check Collection is empty or not
	
	System.out.println("Check the collection is empty true or false");
	System.out.println(list3.isEmpty());
	System.out.println(list1.isEmpty());
	System.out.println(list2.isEmpty());
	
  }
}
