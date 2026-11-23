/** CS515 Assignment 1P

Filename: Nil.java

Name: Timothy Rybecky

Section: X

Date: 2/9/23

Collaboration Declaration: <NONE>

Collaboration: <anyone who may have helped that wasn’t an instructor or TA>

*/

package funlist;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import static funlist.List.cons;

public final class Nil<T> implements List<T> {

  private Nil() {
    // make Nil a singleton; equals and hashCode not redefined
  }

  /* Must be defined here and not in List to avoid class initialization deadlocks. */
  final static Object TheNil = new Nil<Void>();

  @Override
  public String toString() {
      // Done
      //=========================================================================================================================================
      return "List()";                                                              //Return a string of a empty list                          ==
      //=========================================================================================================================================
  }

  public T head() throws NoSuchElementException{

      //=========================================================================================================================================
      throw new NoSuchElementException("Please input another element, no head element was found");      //throw NoSuchElementException         ==
      //=========================================================================================================================================
    
  }

  public List<T> tail() throws NoSuchElementException {
      //=========================================================================================================================================
      throw new NoSuchElementException("Please input another element, no tail element was found");      //throw NoSuchElementException         ==
      //=========================================================================================================================================
       
  }

  public T last() throws NoSuchElementException {
      // To Implement
      //=========================================================================================================================================
      throw new NoSuchElementException("Please input another element, no last element was found");      //throw NoSuchElementException         ==
      //=========================================================================================================================================
  }

  public boolean isEmpty() {
      // To Implement
      //=========================================================================================================================================
      boolean isEmpty = true;                                                      //isEmpty returns true if the method is called              ==
      return isEmpty;                                                              //return true                                               ==
      //=========================================================================================================================================
  }

  public boolean nonEmpty() {
      // To Implement
      boolean nonEmpty = false;
      return nonEmpty;
  }

  public int length() {
    //=========================================================================================================================================
    int total = 0;                                                                                //set total equal to 0                     ==
    return total;                                                                                 //return 0                                 ==
    //=========================================================================================================================================
  }
  public List<T> take(int count) throws IllegalArgumentException {
      // To Implement
      //=========================================================================================================================================
      throw new IllegalArgumentException("No element available to take from");                          //throw IllegalArgumentException       ==
      //=========================================================================================================================================
  }

  public List<T> drop(int count) throws IllegalArgumentException{
      // To Implement
      throw new IllegalArgumentException("No element found");

  }

  public List<T> reverse() {
      // To Implement
      return (funlist.List<T>) TheNil;
  }

  public T getAt(int index) throws NoSuchElementException {
      // To Implement
    int total = length();
      while (index == total) {
        throw new NoSuchElementException("No element found");
      }
      throw new IllegalArgumentException("No element found");
  }

  public List<T> join(List<T> other) throws NullPointerException{
      // To Implement
      //
      return other;
      
  }

  public List<T> append(T value) {
      // To Implement
      return null;
  }
}
