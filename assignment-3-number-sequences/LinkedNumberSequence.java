// LinkedNumberSequence.java

/****************************************************************

LinkedNumberSequence represents a sequence of real numbers.
Such a sequence is defined by the interface NumberSequence.
The class uses linked nodes to store the numbers in the sequence.

Author
Fadil Galjic
Completed by: Antreas Patsiantos (all the methods under "add code here")

****************************************************************/

public class LinkedNumberSequence implements NumberSequence
{
    private class Node
    {
        public double number;
        public Node next;

        public Node (double number)
        {
            this.number = number;
            next = null;
        }
    }

    // the first node in the node-sequence
    private Node first;

    // create the sequence
    public LinkedNumberSequence (double[] numbers)
    {
        if (numbers.length < 2)
            throw new IllegalArgumentException("not a sequence");

        first = new Node(numbers[0]);
        Node n = first;
        for (int i = 1; i < numbers.length; i++)
        {
            n.next = new Node(numbers[i]);
            n = n.next;
        }
    }

    // toString returns the character string representing this
    // sequence
    public String toString ()
    {
        String s = "";
        Node n = first;
        while (n.next != null)
        {
            s = s + n.number + ", ";
            n = n.next;
        }
        s = s + n.number;

        return s;
    }

    // add code here

    // length returns the number of numbers in this sequence.
    public int length ()
    {
        int size = 0;
        Node n = first;
        while (n != null)
        {
            size++;
            n = n.next;
        }

        return size;
    }

    // upperBound returns an upper bound for this sequence.
    public double upperBound ()
    {
        double max = first.number;
        Node n = first.next;

        while (n != null)
        {
            if (n.number > max)
            {
                max = n.number;
            }
            n = n.next;
        }

        return max;
    }

    // lowerBound returns a lower bound for this sequence.
    public double lowerBound ()
    {
        double min = first.number;
        Node n = first.next;

        while (n != null)
        {
            if (n.number < min)
            {
                min = n.number;
            }
            n = n.next;
        }

        return min;
    }

    // numberAt returns the number at the specified position
    // in this sequence.
    // The method throws IndexOutOfBoundsException if the
    // position is wrong.
    public double numberAt (int position) throws IndexOutOfBoundsException
    {
        if (position < 0)
        {
            throw new IndexOutOfBoundsException();
        }

        int count = 0;
        Node n = first;

        while (n != null)
        {
            if (count == position)
            {
                return n.number;
            }
            count++;
            n = n.next;
        }

        throw new IndexOutOfBoundsException();
    }

    // positionOf returns the position of the first occurance of
    // the specified number in this sequence.
    // If the number is not present in the sequence, -1 is returned.
    public int positionOf (double number)
    {
        int count = 0;
        Node n = first;

        while (n != null)
        {
            if (number == n.number)
            {
                return count;
            }
            count++;
            n = n.next;
        }

        return -1;
    }

    // isIncreasing returns true if this sequence is increasing,
    // else false is returned.
    public boolean isIncreasing ()
    {
        Node n = first;

        while (n.next != null)
        {
            if (n.number >= n.next.number)
            {
                return false;
            }

            n = n.next;
        }

        return true;
    }

    // isDecreasing returns true if this sequence is decreasing,
    // else false is returned.
    public boolean isDecreasing ()
    {
        Node n = first;

        while (n.next != null)
        {
            if (n.number <= n.next.number)
            {
                return false;
            }

            n = n.next;
        }

        return true;
    }

    // contains returns true if this sequence contains the
    // specified number, else false is returned.
    public boolean contains (double number)
    {
        // is there a way to call my previous method positionOf and check if it is -1?
        Node n = first;

        while (n != null)
        {
            if (n.number == number)
            {
                return true;
            }

            n = n.next;
        }

        return false;
    }

    // add adds the specified number to the end of this sequence.
    public void add (double number)
    {
        Node node = new Node (number);

        if (first == null)
            first = node;
        else
        {
            Node n = first;

            while (n.next != null)
            {
                n = n.next;
            }
            n.next = node;
        }
    }

    // insert inserts the given number at the specified position
    // in this sequence.
    // The method throws IndexOutOfBoundsException if the
    // position is wrong.
    public void insert (int position, double number) throws IndexOutOfBoundsException
    {
        // is there a way to call my previous method length?
        int size = 0;
        Node w = first;
        while (w != null)
        {
            size++;
            w = w.next;
        }

        if (position < 0 || (size - 1) < position)
        {
            throw new IndexOutOfBoundsException("wrong position");
        }

        Node node = new Node (number);

        if (position == 0)
        {
            node.next = first;
            first = node;
        }
        else
        {
            Node n = first;
            for (int i = 1; i < position; i++)
            {
                n = n.next;
            }
            node.next = n.next;
            n.next = node;
        }
    }

    // removeAt removes the number at the specified position
    // in this sequence.
    // The method throws IndexOutOfBoundsException if the
    // position is wrong.
    // The method throws IllegalStateException if there are
    // just two numbers in the sequence.
    public void removeAt (int position)
        throws IndexOutOfBoundsException, IllegalStateException
    {
        int size = 0;
        Node w = first;
        while (w != null)
        {
            size++;
            w = w.next;
        }

        if (position < 0 || (size - 1) < position)
        {
            throw new IndexOutOfBoundsException("wrong position");
        }

        if (size == 2)
        {
            throw new IllegalStateException();
        }

        Node n = first;

        if (position == 0)
        {
            first = first.next;
        }
        else
        {
            for (int i = 1; i < position; i++)
            {
                n = n.next;
            }

            n.next = n.next.next;
        }
    }

    // asArray returns an array containing all of the numbers in
    // this sequence, in the same order as in the sequence.
    public double[] asArray ()
    {
        int size = 0;
        Node w = first;
        while (w != null)
        {
            size++;
            w = w.next;
        }

        double array[] = new double[size];

        Node n = first;
        for (int i = 0; i < size; i++)
        {
            array[i] = n.number;

            n = n.next;
        }

        return array;
    }
}
