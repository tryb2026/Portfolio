

/** CS515 Assignment 2L

Filename: Queue.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 2/14/23

Collaboration Declaration: <NONE>

Collaboration: <anyone who may have helped that wasn’t an instructor or TA>

*/

public class Queue<T> {

    private Node _front;
    private Node _rear;
    private int _size;

    private class Node {
        T data;
        Node next;

        public Node(T e) {
            this.data = e;
        }

        public Node(T e, Node n) {
            this(e);
            this.next = n;
        }
    }




    public Queue() {
        //initializing the front, rear and size and nextItem of the list
        this._front = _front;
        this._rear = _rear;
        this._size = 0;
    }

    public Queue(Queue<T> q) {
        //initialziing the front, rear, size and nextItem to queue Q
        this._front = q._front;
        this._rear = q._rear;
        this._size = q._size;
    }

    public void enqueue(T e) {

        Node temp = new Node(e);
        //if the front is null
        if (_front == null) {
            _front = temp;
            _rear = temp;
        } else {
            _rear.next = temp;
            _rear = temp;
        }     
        _size += 1;
    }

    public T dequeue() {
        Node initialFront = this._front;
        Node nextFront = this._front.next;
        Node initialRear = this._rear;
        if (initialFront == null) {
            initialRear = null;
            _rear = null;
        }
        
        _front = _front.next;
        _size--;
        // returns the data from the removed list item
        return initialFront.data;
    }

    public int size() {
        //returns the next item in the linked list
        return _size;
    }

    public boolean isEmpty() {
        
        if (size() == 0) {
            return true;
        } else {
            return false;
        }

    }

    public String toString() {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < size(); i++) {
            str.append(this._front);
            if (_front != null) {
                this._front = this._front.next;
                return str.toString();
            } else {
                return str.toString();
            }

        }
        return str.toString();
    }
}