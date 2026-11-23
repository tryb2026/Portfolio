/** CS515 Lab 1L

File: Queue.java

Name: Timothy Rybecky

Section: 

Date: 2/3/23

Collaboration Declaration: <None>

Lab Partner: <none>

Collaboration: <anyone who may have helped that was not the primary partner>

*/


package queue;

import exceptions.EmptyQueueException;

/*
 * Circular array implementation of int queue.
 */
public class Queue {
    //=========================================================================================================================================
    final int INIT_CAP = 10;                            // Max number of elements in queue to start                                          ==
    private int[] item;                                 // Array of queue elements                                                           ==
    private int front;                                  // Index of queue front                                                              ==
    private int rear;                                   // How many elelemnts are in queue                                                   ==
    private int capacity;                               // Current capacity of the queue                                                     ==
    private int size;                                   //used to track the size of the new queues                                           ==
    //=========================================================================================================================================
    
    /**
     * Constructor creates stack with default capacity.
     */ 
    public Queue() {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        //=========================================================================================================================================
        this.front = 0;                                 //initializing front to 0                                                                ==
        this.rear = -1;                                 //initializing the rear to -1                                                            ==
        this.capacity = INIT_CAP;                       //initializing the capacity to INIT_CAP which is set equal to 10                         ==
        this.item = new int[INIT_CAP];                  //setting the item array equal to [0,1,2,3,4,5,6,7,8,9]                                  ==
        this.size = 0;                                  //setting the size equal to 0 this will change as the temporary list is occupied.        ==
        //=========================================================================================================================================
    }

    /**
     * Constructor creates stack with the given capacity.
     */
    public Queue(int capacity) {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        //=========================================================================================================================================
        this.front = 0;                                 //initializing the front of the list equal to 0                                          ==
        this.rear = 0;                                  //initializing the rear of the list equal to 0                                           ==
        this.item = new int[INIT_CAP];                  //initializing the item array to a capacity of 10 [0,1,2,3,4,5,6,7,8,9]                  ==
        this.capacity = capacity;                       //initializing the capacity equal to 10                                                  ==
        this.size = 0;                                  //initializing the temporary  size to 0                                                  ==
        //=========================================================================================================================================
        
    }
    
    /**
     * Creates a queue identical to the one given.
     * @param q the queue to make a copy of
     */
    public Queue(Queue q) {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        //=========================================================================================================================================
        this.capacity = q.capacity;                     //initializing the capacity (10) equal to the queues capacity which now will be 10       ==
        this.front = q.front;                           //initializng the front (0) equal to the queues front which is now 0                     ==
        this.rear = q.rear;                             //initializing the rear (0) equal to the queues rear which is also 0                     ==
        this.item = q.item;                             //initializing the queues item equal to 10 so the new array is [0,1,2,3,4,5,6,7,8,9]     ==
        this.size = q.size;                             //initializing the temporary size(0) equal to the queue's size of 0                      ==
        //=========================================================================================================================================
    }

    /**
     * Adds an element to the end of qeueue.
     * Precondidtion: queue is not full.
     * @param data an integer to add to the end of the queue
     */
    public void enqueue(int data) {
       //==========================================================================================================================================
        boolean isFull = full();                                                            //calculates if the list is full                     ==
        int listFront = this.front;                                                         //gives the value for the frront of the list         ==
        //=========================================================================================================================================
        if (isFull) {                                                                       //if the queue is full                               ==
            this.capacity = capacity * 2;                                                   //multiply the capacity by 2                         ==
            int [] enqueueList = new int [capacity];                                               //create a temp array equal to 10             ==
                                                                                            //the current array [0,1,2,3,4,5,6,7,8,9]            ==
            System.arraycopy(item,front, enqueueList, front, item.length - front );                //copy the arrays values to update the size   ==
            //=====================================================================================================================================
            if (listFront != 0) {                                                          //if the front of the array is not equal to 0         ==
                System.arraycopy(item, 0, enqueueList, item.length, front );                       //reverse the array                           ==
            }                                                                               //                                                   ==
            //=====================================================================================================================================
            item = enqueueList;                                                             //initialize item equal to the new temporary array   ==
            int end = listFront + size;                                                     //initialize end equal to the sum of  front + size   ==
            item[end] = data;                                                               //populate item's new array to the data              ==
            size++;                                                                         //increment size by one                              ==
            //======================================================================================================================================
        } else {                                                                            //else                                                ==
            rear = (rear + 1) % capacity;                                                   //initialize rear to equal: rear + one modulo capacity==
            item[rear] = data;                                                              //initialize item with rears new data                 ==
            size++;                                                                         //increment size by one                               ==
        }                                                                                   //                                                    ==
        //==========================================================================================================================================
    }

    /**
     * Removes an element from the front of the queue.
     * Throws EmptyQueueException if no elems in queue.
     * @return the integer removed from the front of the queue
     */
    public int dequeue() throws EmptyQueueException {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        boolean isEmpty = empty();
        boolean notEmpty = full();
        int completeList = (front + 1) % capacity;
        //=========================================================================================================================================
        while (isEmpty) {                                                              //while the quueue is empty                               ==
            throw new EmptyQueueException("Cannot find Queue.");         //throw EmptyQueueException "cannot find queue"            ==
        }                                                                             //                                                         ==
        //=========================================================================================================================================
        int list = item[front];                                                       //initialize deq equal to the front of the list             ==
        front = completeList;                                                        //initialize the front equal to front plus 1 modulo capacity ==
        size--;                                                                      //decrement size by one                                      ==
        return list;                                                                 //return the new list                                        ==
        //==========================================================================================================================================
    }

    /**
     * Builds a String based off the state of the queue.
     */
    public String toString() {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
         //=========================================================================================================================================
        StringBuilder sb = new StringBuilder();                                        //initialize sb to the new StringBuilder                    =
        for (int i = this.front; i < this.rear; i++) {                                 //while the front of the list is less than rear increment i =
             sb.append(this.item[i]);                                                  //build the string item with the values 1-10                =
             sb.append(" ");                                                           //append and build the empty string                         =
        }                                                                              //for example 0,1,2,3,4,5,6,7,8,9                           =
                                                                                       //end of for loop                                           =
        return sb.toString();                                                          //return the final string                                   =
         //=========================================================================================================================================
    }


    /**
     * Returns the number of elements currently in the queue.
     * @return an integer representing the size of the queue
     */
    public int size() {
         //=========================================================================================================================================
        int initialValue = 0;                                                   //initializing initialValue to equal 0                             =
        int [] total = this.item;                                               //initializing a temporary total value equal to the item array     =
        int initialSize = this.size;                                            //iniitialzing a temporary size                                    =
        while (total == null) {                                                 //while the total array is empty return 0                          =
            return initialValue;                                                //return 0 to end the loop                                         =
        }                                                                       //end of while loop                                                =
        return initialSize;                                                     //example: list of a size of 10 would return 10                    =
         //=========================================================================================================================================
    }

    /**
     * Returns whether or not the queue is empty.
     * @return true if queue is empty, false otherwise
     */
    public boolean empty() {
        int initialValue = 0;
        int empty = this.size;
        boolean cont = true;
        boolean end = false;
        while (empty == initialValue) {
            return cont;
        } 


        return end;

    }

    /**
     * Returns whether or not the queue is full.
     * @return true if queue is full, false otherwise
     */ 
    public boolean full() {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        int initialValue = capacity;
        int initialSize = size;
        boolean cont = true;
        boolean end = false;
        while (initialSize == initialValue) {
            return cont;
        }
        return end;
    }

    /**
     * Returns the current capacity of the queue.
     * @return an int representing the current queue capacity
     */
    public int capacity() {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        return this.capacity;
    }

    /**
     * Returns the element at the front of the queue (does not remove it).
     * Throws EmptyStackException if no elements in queue.
     * @return the int at the front of the queue
     */
    public int front() throws EmptyQueueException {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        boolean isEmpty = empty();
        while (isEmpty) {
            throw new EmptyQueueException("Can not find queue");
        } 
            return item[front];
    }
}