/** CS515 Lab 4L 

File: Cons.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 2/26/2023

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <none>

*/

package recfunlist;

import static recfunlist.List.cons;
import static recfunlist.List.nil;

import java.util.NoSuchElementException;

public final class Cons<T> implements List<T> {

    private final T head;
    private final List<T> tail;

    Cons(T head, List<T> tail) {
        this.head = head;
        this.tail = tail;
    }

    @Override
    public int hashCode() {
        return 19 * tail.hashCode() + head.hashCode();
    }

    public T head() {
        return head;
    }

    public List<T> tail() {
        return tail;
    }

    public boolean isEmpty() {
        return false;
    }

    public boolean nonEmpty() {
        return true;
    }

    public List<T> append(T value) {
        return join(cons(value, nil()));
    }

    @Override
    public boolean equals(Object any) {

        if( !(any instanceof Cons<?>)) {
            return false;
        }

        Cons<?> list = (Cons<?>)any;

        return this.head().equals(list.head()) && this.tail().equals(list.tail());
    }

    // STEP 1
    public int length() {
        // DONE
        List<T> currentList = this;
        int emptyList = 0;
        int incrementList = 1;
        if (currentList.equals(nil())) {
            return emptyList;
        } else {
            currentList = currentList.tail();
            return incrementList + currentList.length();
        }
    }



    // STEP 2
    public T last() {
        // DONE
        List<T> currentList = this;
        if (currentList.tail().equals(nil())) {
            return currentList.head();
        } else {
            currentList = currentList.tail();
            return currentList.last();
        }
    }

     // STEP 3
    public T getAt(int index) {
        // TO IMPLEMENT
        List<T> currentList = this;
        //recursively find and return the element stored at the specified index
        //Similar to the length method one of the base cases is handled already by Nil.java
        //base case if Index is > length
        int baseCase = 0;
        int recursive = 1;
        if (index == baseCase) {
            return currentList.head();
        } else {
            return currentList.tail().getAt(index - recursive);
        }

    }

    // STEP 4
    public List<T> join(List<T> other) {
        
        return cons(this.head(),this.tail().join(other));
    }

    // STEP 5
    public List<T> take(int count) {
        // TO IMPLEMENT
        /**
         * recursively create a list out of the first count items

· Utilize a recursive helper function

· Consider the base cases carefully, and what should they return

o Taking more items than contained in the list—What state is the list in?

o Taking the correct number of items—What is the value of count?

· Recursive case—Use recursion in the way you construct a new Cons, by calling the helper function as the part that becomes the new tail
         */
        if (count < 0) {
            throw new IllegalArgumentException();
        }
        if (count == 0) {
            return nil();
        }
        return cons(head(), takeHelper(tail(), count - 1));
       
         
    }

    // STEP 5 helper
    private List<T> takeHelper(List<T> l, int count) {
        // TO IMPLEMENT

        //create a list out of the first ocunt items 
        //base cases
        List<T> emptyList = nil();
        int baseCase = 0;
        boolean empty = l.isEmpty();
        while (empty) {
            return emptyList;
        }
        while (count == baseCase) {
            return nil();
        }

            return cons(l.head(), takeHelper(l.tail(), count - 1));
        
    }

    // STEP 6
    public List<T> drop(int count) {
        // TO IMPLEMENT
        int baseCase = 0;
        if (count < baseCase) {
            throw new IllegalArgumentException("No Argument was found");
        } else {
        List<T> recursiveCase = dropHelper(this, count);
        return recursiveCase;
        }
        
    }

    // STEP 6 helper
    private List<T> dropHelper(List<T> l, int count) {
        // TO IMPLEMENT
        if (count == 0 || l instanceof Nil) {
           return l;
        } else if (l instanceof Nil) {
            return l;
        } else {
            List<T> recursiveCase = dropHelper(l.tail(), count - 1);
            return recursiveCase;
        }
    }

    // STEP 7
    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        // TO IMPLEMENT

        Cons<T> tempList = this;    
    
        StringBuilder list = new StringBuilder();
        list.append("List(");
        if (tempList.head != nil()) {
            list.append(tempList.head).append(",");
        }
        for (int i = 1; i < length(); i++) {
            tempList = (Cons<T>) tempList.tail;
            list.append(tempList.head());
            if (i < length() - 1) {
                list.append(",");
            }
        }
        list.append(")");
        return list.toString();
    
    }

    // STEP 7 helper
    private StringBuilder toStringHelper(List<T> list, StringBuilder str) {
        // TO IMPLEMENT

        Cons <T> tempList = this;
        str.append("List(");
        if (tempList.head != nil()) {
            str.append(tempList.head).append(",");
        }
        for (int i = 1; i < length(); i++) {
            tempList = (Cons<T>) tempList.tail;
            list.append(tempList.head());
            if (i < length() - 1) {
                str.append(",");
            }
        }
        str.append(")");
        return str;
        
    }

    // STEP 8
    public List<T> reverse() {
        // DONE
        return reverseHelper(this, nil());
    }

    // STEP 8 helper
    private List<T> reverseHelper(List<T> list, List<T> rev) {
        // DONE
        boolean emptyList = list.isEmpty();
        if (emptyList) {
            return rev;
        } else {
        return reverseHelper(list.tail(), cons(list.head(), rev));
        }
    }
}
