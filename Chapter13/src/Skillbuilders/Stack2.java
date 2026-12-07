package Skillbuilders;

public class Stack2
{
	private Object[] data;
	private int top;
	
	//Constructor method
	public Stack2(int maxItems)
	{
		data = new Object[maxItems];
		top = -1;
	}
	
	public Object top()
	{
		return(data[top]);
	}
	
	public Object pop()
	{
		top = top - 1;
		return(data[top]);
	}
}

