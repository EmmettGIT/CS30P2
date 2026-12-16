package Mastery;

public class QueueListTest
{
    public static void main(String[] args)
    {
        QueueList queue = new QueueList();

        queue.enqueue("Apple");
        queue.enqueue("Banana");
        queue.enqueue("Orange");

        System.out.println("Front: " + queue.peek());

        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());

        System.out.println("New Front: " + queue.peek());
        System.out.println("Queue Size: " + queue.size());
        System.out.println("Is Empty: " + queue.isEmpty());
    }
}

/*
SCREEN DUMP

Front: Apple
Removed: Apple
Removed: Banana
New Front: Orange
Queue Size: 1
Is Empty: false
*/