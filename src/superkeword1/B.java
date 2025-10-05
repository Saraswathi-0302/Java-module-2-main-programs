package superkeword1;

public class B extends A
{
    int x=100;
    int y=200;
    
    public void print()
    {
    	int x=11;
    	int y=22;
    	System.out.println(x);
    	System.out.println(y);
    	System.out.println(this.x);
    	System.out.println(this.y);
    	System.out.println(super.x);
    	System.out.println(super.y);
    }
}
