package Abstraction1;

public class BankFactory 
{
    public void get(Bank b)
    {
    	if(b instanceof HdfcBank)
    	{
    	    HdfcBank h1=new HdfcBank();
    	    h1.amount();
    	    h1.roi();
    	    h1.tenure();
    	}
    	
    	else if(b instanceof IndianBank)
    	{
    		IndianBank i1=new IndianBank();
    		i1.amount();
    		i1.roi();
    		i1.tenure();
    	}
    	
    	else if(b instanceof IciciBank)
    	{
    		IciciBank i2=new IciciBank();
    		i2.amount();
    		i2.roi();
    		i2.tenure();
    	}
    	
    	else
    	{
    		IdfcBank i3=new IdfcBank();
    		i3.amount();
    		i3.roi();
    		i3.tenure();
    	}
    }
}
