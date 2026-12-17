package Skillbuilders;

import java.util.ArrayList;

public class Queue3
{
    private ArrayList<Object> data;

    public Queue3()
    {
        data = new ArrayList<Object>();
    }

    public Object front()
    {
        if (isEmpty())
        {
            throw new IllegalStateException("Queue is empty.");
        }

        return data.get(0);
    }

    public Object dequeue()
    {
        if (isEmpty())
        {
            throw new IllegalStateException("Queue is empty.");
        }

        return data.remove(0);
    }

    public void enqueue(Object item)
    {
        data.add(item);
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
        Queue3 q = new Queue3();

        System.out.println("Adding items to queue.");
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front of queue: " + q.front());
        System.out.println("Items in queue: " + q.size());

        System.out.println("Removing front item.");
        q.dequeue();

        System.out.println("Front of queue: " + q.front());
        System.out.println("Items in queue: " + q.size());

        System.out.println("Adding another item.");
        q.enqueue(40);

        System.out.println("Front of queue: " + q.front());
        System.out.println("Items in queue: " + q.size());
    }
}
