
/** CS515 Lab 1L

File: Stack.java

Name: Timothy Rybecky

Section: 

Date:   2/3/23

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <anyone who may have helped that was not the primary partner>

*/
package stack;

import exceptions.*;

public class Stack {
    //=========================================================================================================================================
    private final int INIT_CAP = 8; // Max number of elements in stack to start                                                              ==
                                    //                                                                                                       ==
    private int[] item;             // Dynamic integer array                                                                                 ==
    private int top;                // Index of stack top                                                                                    ==
    private int capacity;           // Current capacity of the stack                                                                         ==
    private int size;               //temporary size for the new array's                                                                     ==
    //=========================================================================================================================================

    /**
     * Constructor creates stack with default capacity.
     */
    public Stack() {
        //=========================================================================================================================================
        this.capacity = INIT_CAP;    //initializing the capacity to 8                                                                            ==
        this.top = -1;               //initializing the top of the stack to -1                                                                   ==
        this.size = 0;               //initializing the size to 0                                                                                ==
        this.item = new int[capacity]; //initializing the dynamic integer array to a new array of size 8                                         ==
        //=========================================================================================================================================
        
    }

    /**
     * Constructor creates stack with the given capacity.
     */
    public Stack(int capacity) {
        //=========================================================================================================================================
        this.capacity = capacity;   //initializing the capacity to itself                                                                        ==
        this.top = -1;              //initializing the top of the stack to -1                                                                    ==
        this.item = new int[capacity]; //initializing the dynamic integer array to size of 8                                                     ==
        this.size = 0;                 //initializing the temporary array size is 0                                                              ==
        //=========================================================================================================================================

    }

    /**
     * Copy consructor creates a new stack which is a deep copy of given stack.
     * @param s the stack to copy
     */
    public Stack(Stack s) {
        //=========================================================================================================================================
        this.capacity = s.capacity;     //initializing the stacks capacity equal to the original capacity                                        ==
        this.top = s.top;               //initializing the stacks top value to the original top value                                            ==
        this.item = s.item;             //initializing the stacks item value equal to the original item value                                    ==
        this.size = s.size;             //initializing the stacks temporary size value to the original size                                      ==
        //=========================================================================================================================================
      
    }

    /**
     * Pushes an element on the stack. If stack full, double in size.
     * @param data the element to be pushed on stack
     */
    public void push(int data) {
        //=========================================================================================================================================
        if (size == capacity) {             //if the temporary size is equal to 8 multiply the capacity by 2                                     ==
            capacity = capacity * 2;        //multiply the capacity by 2 and set the capacity equal to the sum of capacity multiplied by 2       ==
            int[] temp = new int[capacity]; //set the temporary array equal to an array of 8 values example: [0,1,2,3,4,5,6,7]                   ==
            //=====================================================================================================================================
            for (int i = 0; i < item.length; i++) { //while i is zero and i is less than 8 increment I by one                                    ==
                temp[i] = item[i]; //initialize the temp list equal to the items list now the array will look like [1,2,3,4,5,6,7,8]             ==
            }   //                                                                                                                               ==
            //=====================================================================================================================================
            this.item = temp;   //initializing items array of 8 values equal to the 8 value array of temp                                        ==
        }   //                                                                                                                                   ==
        this.top++;             //incrementing tops value by one. initial value -1 new value 0                                                   ==
        this.item[top] = data;  //setting the item array to with the new value of 0 and setting it equal to data which is now [0,1,2,3,4,5,6,7,8]==
        size++;                 //incrementing size by one                                                                                       ==
        //=========================================================================================================================================
    }
    


    /**
     * Pops the top element from the stack and returns it.
     * Throws EmptyStackException if no element to pop.
     * @return the top element in the stack
     */
    public int pop() throws EmptyStackException {
          /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
         //=========================================================================================================================================
        while (empty()) {                                                     //if the list is empty                                             ===
            throw new EmptyStackException("No Stack found");    //if the list is empty throw new EmptyStackException and print error==
         //=========================================================================================================================================
        }                                                                    //if the list is not empty                                           ==
            int pop = item[top];                                             //set the item array starting at -1                                  ==
            top--;                                                           //decrement top by one and have the array start at 0                 ==     
            size--;                                                          //decrement size by one        
            return pop;                                                      //return the array [0,1,2,3,4,5,6,7]                                 ==
         //=========================================================================================================================================
    }

    /**
     * Returns the top element from the stack (not removed).
     * Throws EmptyStackException if no element to return.
     * @return the integer at the top of the stack
     */
    public int top() throws EmptyStackException {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
         //=========================================================================================================================================
        if (empty()) {                                                          //if the list is empty                                           ===
            throw new EmptyStackException("No stack found");      //throw EmptyStackException "No Stack found"                      ===
        } else {                                                                // else return the new array with top as the front of the array   ===
        return item[top];                                                       //return the array [1,2,3]                                        ===
        }                                                                       //                                                                ===
         //==========================================================================================================================================
    }

    /**
     * Returns whether or not the stack is empty.
     * @return true if stack is empty, false otherwise
     */
    public boolean empty() {
        /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        //==========================================================================================================================================
        boolean cont = true;                                                    //cont is used to tell if the value is true                       ==
        boolean end = false;                                                    //end is used to tell if the value is false                       ==                                                    
        int empty = -1;                                                           //emp equals -1                                                   ==
        //==========================================================================================================================================
        while (top == empty) {                                                   //while the top is equal to emp                                   ==
            return cont;                                                        //return true                                                     ==
        }                                                                       //                                                                ==
        //==========================================================================================================================================
        return end;                                                             //return false to end the loop                                    ==
        //==========================================================================================================================================
    }

    /**
     * Returns the number of elements currently on the top of the stack.
     * @return an integer repsenting how many elements are on stack
     */
    public int size() {
         /**
         * DO NOT MESS WITH THIS IT IS COMPLETE AND WILL CHANGE THE OUTPUT IF THE VALUES ARE CHANGED
         */
        //==========================================================================================================================================
        int stack = top + 1;                                                    //stack is used as a holder to hold the value of -1 + 1 = 0       ==
        int initial = 0;                                                        //initial is used as the holder value for 0                       ==
        int [] initialItemArray = this.item;
        //==========================================================================================================================================
        while (initialItemArray == null) {                                      //if the item array is null or empty                              ==
            return initial;                                                     //return 0                                                        ==
        }                                                                       //                                                                ==                                             
            return stack;                                                       //return the acutal size                                          ==
                                                                                //                                                                ==
        //==========================================================================================================================================
    }

    /**
     * Returns the capacity of the stack.
     * @return an integer representing the capcity of the stack
     */
    public int capacity() {
        //==========================================================================================================================================
        int initialCapacity = this.capacity;                                     //initializing a temporary initialCapacity                       ==
        return initialCapacity;                                                  //returns the capacity which is equal to 8                       ==
                                                                                //the capacity should show an array like [0,1,2,3,4,5,6,7]        ==
        //==========================================================================================================================================                                                               
    }

    /**
     * Equality operator override compares two stacks for equality.
     * @param otherStack the stack being compared to
     * @return true if stacks are equal, false otherwise
     */
    @Override
    public boolean equals(Object s) {
        if (!(s instanceof Stack)) {
            return false;
        } else {
        Stack otherStack = (Stack) s;
        
        // FIX-ME: compare the stacks!
        boolean cont = true;
        boolean end = false;
        //comparing if the size's of the stacks are not equal to one another
        if (this.size() != otherStack.size()) {
            return end;
        } 
        for (int i = 0; i < this.size(); i++) {
            while (this.item[i] != otherStack.item[i]) {
                return end;
            }
        }

        return cont;
        }
    }

    /**
     * Builds a string based on the contents of the stack.
     * @return the string representing the stack
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        
        // Build string from stack top to bottom
        for (int i = this.top - 1; i >= 0; i--) {
            sb.append(this.item[i]);
            sb.append("\n");
        }
        return sb.toString();
    }

}