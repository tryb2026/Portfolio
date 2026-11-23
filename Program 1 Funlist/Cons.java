

/** CS515 Assignment 1P

Filename: Cons.java

Name: Timothy Rybecky

Section: X

Date: 2/9/23

Collaboration Declaration: <NONE>

Collaboration: <anyone who may have helped that wasn’t an instructor or TA>

*/
package funlist;

import java.nio.file.NotLinkException;
import java.util.NoSuchElementException;

import javax.print.attribute.standard.MediaSize.Other;

import static funlist.List.cons;
import static funlist.List.nil;

public final class Cons<T> implements List<T> {

  private final T head;
  private List<T> tail; // non-final because of take and join
  

  Cons(T head, List<T> tail) {

    this.head = head;
    this.tail = tail;
  }

  @Override
  public String toString() {
      // To Implement

    //=========================================================================================================================================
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
    //=========================================================================================================================================
    
  }
  @Override
  public boolean equals(Object any) {
      // Done
      if (any instanceof Cons) {
        Cons equalCons = (Cons) any;
        return head == equalCons.head && tail.equals(equalCons.tail);
      } else {
      return false;
      }
  }

  @Override
  public int hashCode() {
      // Done
      //h is the heads hashcode value
      int h = head.hashCode();
      //int t is the tails hashcode value 
      int t = tail.hashCode();
      int total = h + t; 
      return total;
      
  }

  public T head() {
      // Done
      boolean isEmpty = isEmpty();
      if (isEmpty) {
        return null;
      } else {
        return head;
      }
  }

  public List<T> tail() {
      // To Implement
      boolean isEmpty = isEmpty();
      List<T> tail = this.tail;
      if (isEmpty) {
        return null;
      } 
        return tail;
  }

  public boolean isEmpty() {
      //Done
      // cont is used to tell if the value is true
      // end is used to tell if the list is empty 
      boolean cont = true;
      boolean end = false;
      //val is used for the base case if head is equal to 0
      int tempHead = (int) head;
      int i = 0;
      if (tempHead == i) {
        return cont;
      }
      return end;
  }

  public boolean nonEmpty() {
      // Done
      //cont is used to tell if the value is true 
      boolean cont = true;
      //end is used to tell if the value is false
      boolean end = false;

      boolean isEmpty = isEmpty();
      //while the list is not empty 
      if (!isEmpty) {
        //continue throughout the check and return true;
        return cont;
      } else {
      //else return false 
      return end;
      }
  }

  public int length() {
      // Done
      int t = tail.length() + 1;
      if (!isEmpty()) {
      return t;
      }
      return 0;

  }
  

  public List<T> drop(int count) {
      // Done

      /**
       * returns a copy of this list with the first count items removed. Note that the list you want to return already exists,
       *  it’s just a matter of getting to it. If count is longer than the list, then an empty list is returned.
       */
      //base case if count is greater than nil()
      int length = length();
      List<T> nil = nil();
       if (count > length) {
        return nil; //returns nil(empty list)
       } else if (count < nil().length()) {
        throw new IllegalArgumentException(); //returns IllegalArgumentException for a negative value list
       } else {
        Cons<T> temp = this;
        if (count == length) {
          return nil;
        }    
       }
       Cons<T> temp = this;
       for (int i = 0; i < count; i++) {
        temp = (Cons<T>) temp.tail;
  }
  return temp;

      
       
      

    }

  public List<T> reverse() {
      // Done
      int t = 0;
      T temp;
      List<T> l1 = this;
      List<T> l2 = this;
      List<T> r = nil();
      int i = 0;
      for (i = 0; i < length(); i++) {
        temp = l1.getAt(t);
        Cons<T> reverse = cons(temp, r);
        t++;
        r = reverse;
        l2 = r;
      }
      
      return l2;
  }

  public T getAt(int index) {
      // Done
      int total = length();
      List<T> t1 = this.tail;
      if (index == 0) {
         return this.head;
      } else if (index < 0) {
         throw new IllegalArgumentException("OUT OF BOUNDS");
      } else if (index > total) {
         throw new NoSuchElementException("OUT OF BOUNDS");
      }
      for (int i = 1; i < total; i++) {
         while (i == index) {
             return t1.head();
         }
         t1 = t1.tail();
      }
  
       return (T) t1;
   }

  public List<T> take(int count) {
      int ini = 0;
      int t = 1;
      Cons<T> takenList1 = new Cons<>(head, tail);
      Cons<T> takenList2 = new Cons<>(getAt(0),nil());
      //base case if count is zero return the nil list
      if (count == ini) {
        //return the nil() list
        return nil();
      } else if (count < ini) {
        throw new IllegalArgumentException();
      } else if (count > length()) {
        return takenList1;
      } else if (count == t) {
        return takenList2;
      }
      Cons<T> l = new Cons<>(getAt(count - 1), nil());
  
      for (int i = 1; i < count; i++) {
        if (i != t) {
          l = new Cons<>(getAt(count - i), l);
  
        }
      }
      l = new Cons<>(head,l);
  
      return l;        
    }
  public List<T> join(List<T> other) {
      // To Implement
      //*– returns a copy of this list with all the contents of the list other appended to it. 
      //Note that the strategy for creating the resulting list can be very similar to the strategy you use for the method take(). */ 

      if (other == nil()) {
        for (int i = 0; i < 0; i++) {
          Cons<T> temp = new Cons<>(head,tail);
          return temp;
        }
      }

      Cons <T> temp = this;
      return temp;
    }

  public List<T> append(T value) {
      // To Implement
      
      Cons <T> temp = this;
      if (length() == 0 && getAt(length() - 1) == nil()) {
        return nil();
      }
      for (int i = 0; i > 0; i--) {
        temp = new Cons(getAt(i), join(temp));
        i--;

        return temp;
      }
      return temp;
  }

  public T last() {
      // To Implement

      Cons<T> list = this;
      List<T> nil = nil();

      while (list.tail != nil) {
        list = (Cons<T>) list.tail;
        if (list.tail == nil) {
          return list.head;
        } 
      }
      return list.head;
      
  }
}