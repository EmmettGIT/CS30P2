package Mastery;

public class DoublyLinkedList
{
    private class Node
    {
        private String data;
        private Node next;
        private Node prev;

        public Node(String data)
        {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;

    public DoublyLinkedList()
    {
        head = null;
        tail = null;
    }

    public void addAtFront(String data)
    {
        Node newNode = new Node(data);

        if (head == null)
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void addAtEnd(String data)
    {
        Node newNode = new Node(data);

        if (tail == null)
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void remove()
    {
        if (head == null)
        {
            System.out.println("The list is empty.");
            return;
        }

        if (head == tail)
        {
            head = null;
            tail = null;
        }
        else
        {
            head = head.next;
            head.prev = null;
        }
    }

    public void displayList()
    {
        Node current = head;

        System.out.println("Forward List:");

        while (current != null)
        {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void displayReverseList()
    {
        Node current = tail;

        System.out.println("Reverse List:");

        while (current != null)
        {
            System.out.println(current.data);
            current = current.prev;
        }
    }

    public static void main(String[] args)
    {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addAtFront("Apple");
        list.addAtFront("Banana");
        list.addAtEnd("Orange");
        list.addAtEnd("Grape");

        list.displayList();

        System.out.println();

        list.displayReverseList();

        System.out.println();

        list.remove();

        list.displayList();
    }
}

/*
SCREEN DUMP

Forward List:
Banana
Apple
Orange
Grape

Reverse List:
Grape
Orange
Apple
Banana

Forward List:
Apple
Orange
Grape
*/