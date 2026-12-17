package Skillbuilders;

public class LinkedList
{
    private Node head;

    public LinkedList()
    {
        head = null;
    }

    public void addAtFront(String str)
    {
        Node newNode = new Node(str);

        newNode.setNext(head);
        head = newNode;
    }

    public void addAtEnd(String str)
    {
        Node newNode = new Node(str);

        if (head == null)
        {
            head = newNode;
        }
        else
        {
            Node current = head;

            while (current.getNext() != null)
            {
                current = current.getNext();
            }

            current.setNext(newNode);
        }
    }

    public void remove(String str)
    {
        if (head == null)
        {
            return;
        }

        if (head.getData().equals(str))
        {
            head = head.getNext();
            return;
        }

        Node current = head;

        while (current.getNext() != null)
        {
            if (current.getNext().getData().equals(str))
            {
                current.setNext(current.getNext().getNext());
                return;
            }

            current = current.getNext();
        }
    }

    public int size()
    {
        int count = 0;
        Node current = head;

        while (current != null)
        {
            count++;
            current = current.getNext();
        }

        return count;
    }

    public void makeEmpty()
    {
        head = null;
    }

    public String toString()
    {
        Node current = head;
        String listString = "";

        if (current == null)
        {
            return "There are no items in list.";
        }

        while (current != null)
        {
            listString += current.getData() + "\n";
            current = current.getNext();
        }

        return listString;
    }

    private class Node
    {
        private String data;
        private Node next;

        public Node(String newData)
        {
            data = newData;
            next = null;
        }

        public Node getNext()
        {
            return next;
        }

        public void setNext(Node newNode)
        {
            next = newNode;
        }

        public String getData()
        {
            return data;
        }
    }

    public static void main(String[] args)
    {
        LinkedList list = new LinkedList();

        System.out.println("Adding items to linked list.");

        list.addAtFront("Sachar");
        list.addAtFront("Osborne");
        list.addAtFront("Suess");

        System.out.println(list);

        System.out.println("List size: " + list.size());

        System.out.println("Adding an item at the end.");

        list.addAtEnd("Brown");

        System.out.println(list);

        System.out.println("List size: " + list.size());

        System.out.println("Removing an item.");

        list.remove("Osborne");

        System.out.println(list);

        System.out.println("Making list empty.");

        list.makeEmpty();

        System.out.println(list);
        System.out.println("List size: " + list.size());
    }
}
