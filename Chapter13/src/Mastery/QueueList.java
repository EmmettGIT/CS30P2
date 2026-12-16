package Mastery;

public class QueueList
{
    private class Node
    {
        Object data;
        Node next;

        public Node(Object data)
        {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    public QueueList()
    {
        front = null;
        rear = null;
        count = 0;
    }

    public void enqueue(Object item)
    {
        Node newNode = new Node(item);

        if (isEmpty())
        {
            front = newNode;
            rear = newNode;
        }
        else
        {
            rear.next = newNode;
            rear = newNode;
        }

        count++;
    }

    public Object dequeue()
    {
        if (isEmpty())
        {
            return null;
        }

        Object item = front.data;
        front = front.next;

        if (front == null)
        {
            rear = null;
        }

        count--;
        return item;
    }

    public Object peek()
    {
        if (isEmpty())
        {
            return null;
        }

        return front.data;
    }

    public boolean isEmpty()
    {
        return front == null;
    }

    public int size()
    {
        return count;
    }
}
