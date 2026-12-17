package Skillbuilders;

public class Queue2
{
    private Object[] data;
    private int front;
    private int rear;
    private int count;

    public Queue2(int maxItems)
    {
        data = new Object[maxItems];
        front = 0;
        rear = 0;
        count = 0;
    }

    public Object front()
    {
        if (isEmpty())
        {
            throw new IllegalStateException("Queue is empty.");
        }

        return data[front];
    }

    public Object dequeue()
    {
        if (isEmpty())
        {
            throw new IllegalStateException("Queue is empty.");
        }

        Object item = data[front];
        data[front] = null;

        front = (front + 1) % data.length;
        count--;

        return item;
    }

    public void enqueue(Object item)
    {
        if (count == data.length)
        {
            throw new IllegalStateException("Queue is full.");
        }

        data[rear] = item;
        rear = (rear + 1) % data.length;
        count++;
    }

    public boolean isEmpty()
    {
        return count == 0;
    }

    public int size()
    {
        return count;
    }

    public void makeEmpty()
    {
        for (int i = 0; i < data.length; i++)
        {
            data[i] = null;
        }

        front = 0;
        rear = 0;
        count = 0;
    }

    public static void main(String[] args)
    {
        Queue2 q = new Queue2(10);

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
