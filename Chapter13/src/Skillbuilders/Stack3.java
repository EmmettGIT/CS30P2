package Skillbuilders;

import java.util.ArrayList;

public class Stack3
{
    private ArrayList<Object> data;

    public Stack3()
    {
        data = new ArrayList<Object>();
    }

    public void push(Object item)
    {
        data.add(item);
    }

    public Object pop()
    {
        if (isEmpty())
        {
            throw new IllegalStateException("Stack is empty.");
        }

        return data.remove(data.size() - 1);
    }

    public Object top()
    {
        if (isEmpty())
        {
            throw new IllegalStateException("Stack is empty.");
        }

        return data.get(data.size() - 1);
    }

    public boolean isEmpty()
    {
        return data.isEmpty();
    }

    public int size()
    {
        return data.size();
    }

    public void makeEmpty()
    {
        data.clear();
    }

    public static void main(String[] args)
    {
        Stack3 s = new Stack3();

        System.out.println("Adding items to stack.");
        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println("Top of stack: " + s.top());
        System.out.println("Items in stack: " + s.size());

        System.out.println("Removing top item.");
        s.pop();

        System.out.println("Top of stack: " + s.top());
        System.out.println("Items in stack: " + s.size());

        System.out.println("Adding another item.");
        s.push(40);

        System.out.println("Top of stack: " + s.top());
        System.out.println("Items in stack: " + s.size());
    }
}
