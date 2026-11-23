
/** CS515 3P OrderedSets using implementations from 3L

File: OrderedSet.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 2/21/23

Collaboration Declaration:

Lab Partner:  <none>

Collaboration: <none>

*/
package OrderedSet;

import java.security.DrbgParameters.NextBytes;
import java.util.NoSuchElementException;

/**
 * Set implemented with doubly linked list and sentinel head & tail.
 * Supports set operations and iterators.
 * Based on the Java SortedSet: https://docs.oracle.com/javase/7/docs/api/java/util/Set.html
 *                              https://docs.oracle.com/javase/7/docs/api/java/util/SortedSet.html
 * @param <E> the type being stored in the set
 */
public class OrderedSet<E extends Comparable<E>> {

    private Elem head, tail;
    private int size;

    /**
     * Constructs an empty set.
     */
    public OrderedSet() {
        this.head = new Elem();
        this.tail = new Elem();

        this.head.prev = null;
        this.head.next = tail;

        this.tail.prev = head;
        this.tail.next = null;

        this.size = 0;
    }

    /**
     * Copy constructor.
     * @param s the set to be copied
     */
    public OrderedSet(OrderedSet<E> s) {
        // TODO : Implement
        this.head = new Elem();
        this.tail = new Elem();
        this.head.prev = null;
        this.head.next = s.tail;
        this.tail.prev = s.head;
        this.tail.next = null;
        this.size = 0;
    }

    /**
     * Inserts an element and keeps the list sorted.
     * @param value the element to be added
     */
    public void insert(E value) {
        // TODO : DONE

        Elem insertedList = new Elem();
        Elem currentTail = this.tail;
        insertedList.info = value;
        Elem currentHeadList = this.head.next;
        int emptyList = 0;
        while (!currentHeadList.equals(currentTail) && currentHeadList.info.compareTo(insertedList.info) < emptyList){
            currentHeadList = currentHeadList.next;
        }
        if (currentHeadList.equals(currentTail) || insertedList.info.compareTo(currentHeadList.info) != emptyList) {
            currentHeadList.prev.next = insertedList;
            insertedList.prev = currentHeadList.prev;
            insertedList.next = currentHeadList;
            currentHeadList.prev = insertedList;
            this.size++;
        }

    }



    /**
     * Returns whether or not a given element is found in the set.
     * @param value the element being searched for
     * @return true if element found; false otherwise
     */
    public boolean contains(E value) {
        // TODO : DONE

        Elem tempNextHead = this.head.next; 
        Elem nullElement = null;
        Elem tempCurrentTail = this.tail;
        boolean foundElement = true;
        boolean elementNotFound = false;

        while (!tempNextHead.equals(tempCurrentTail)) {
            if (tempNextHead.info == nullElement && value == nullElement) {
                return foundElement;
            } else if (tempNextHead.info != nullElement && tempNextHead.info.equals(value)) {
                return foundElement;
            } else {
                tempNextHead = tempNextHead.next;
            }
        }
        return elementNotFound;
    }

    /**
     * Removes an element from the set if found.
     * @param value the element to be removed
     */
    public void erase(E value) {
        // TODO : DONE
        Elem tempCurrentHeadNext = this.head.next;
        Elem tempCurrentTail = this.tail;
        Elem currentEmptyList = null;
        while (!tempCurrentHeadNext.equals(tempCurrentTail)) {
            if (tempCurrentHeadNext.info != currentEmptyList && tempCurrentHeadNext.info.equals(value)) {
                tempCurrentHeadNext.prev.next = tempCurrentHeadNext.next;
                tempCurrentHeadNext.next.prev = tempCurrentHeadNext.prev;
                tempCurrentHeadNext.prev = currentEmptyList;
                tempCurrentHeadNext.next = currentEmptyList;
                this.size--;
                break;
            }
            tempCurrentHeadNext = tempCurrentHeadNext.next;
        }
    }
    
    /**
     * Removes all the elements from the set.
     */
    public void clear() {
        // TODO : DONE
        Elem nextHead = this.head.next;
        Elem previousTail = this.tail.prev;
        Elem currentTail = this.tail;
        Elem currentHead = this.head;
        nextHead = currentTail;
        previousTail = currentHead;
        this.size = 0;
    }

    /**
     * Returns the size of the set.
     * @return the size of the set
     */
    public int size() {
        return this.size;
    }

    /**
     * Equals method override.
     * @param o the object being compared to
     */
    @Override
    @SuppressWarnings("unchecked")
    public boolean equals(Object o) {
        if (!(o instanceof OrderedSet)) {
            return false;
        }
        OrderedSet<E> otherSet = (OrderedSet<E>) o;

        // TODO : DONE
        
        Elem tempOtherSetsNextHead = otherSet.head.next;
        Elem tempOtherSetsTail = otherSet.tail;
        Elem tempEmptyElement = null;
        Elem tempCurrentSetHead = this.head.next;
        boolean elementIsEqual = true;
        boolean elementNotEqual = false;
        //while the otherSets next head is not equal to the otherSets tail
        while (!tempOtherSetsNextHead.equals(tempOtherSetsTail)) {
            //check if the otherSetsHead info is equal to null
            if (tempOtherSetsNextHead.info == tempEmptyElement) {
                //if the currentSetsHead's info is not equal to null
                if (tempCurrentSetHead.info != tempEmptyElement) {
                    //return false
                    return elementNotEqual;
                }
                //else if check if the currentSetsHead info is equal to null
            } else if (tempCurrentSetHead.info == tempEmptyElement) {
                //return false if the currentHead's info is equal to null
                return elementNotEqual;
                //else if check if the tempOtherSets info is equal to the tempCurrentSets info
            } else if (!tempOtherSetsNextHead.info.equals(tempCurrentSetHead.info)) {
                //return false
                return elementNotEqual;
            }
            //while all the other conditions are met set the currentSetsHead equal to the next Element in the list
            tempCurrentSetHead = tempCurrentSetHead.next;
            //while all the other conditions are met set the otherSets next head equal to the next element
            tempOtherSetsNextHead = tempOtherSetsNextHead.next;
        }
        //return true
        return elementIsEqual;
    }

    /**
     * toString method override for printing set contents.
     * @return a string representing the sets content
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Elem curr = this.head.next;
        while (curr != this.tail) {
            sb.append(curr.info);
            sb.append(" ");
            curr = curr.next;
        }
        return sb.toString();
    }

    /**
     * Perform set union on this set and the given set.
     * (Add elements from other set to this set, if not already present).
     * @param b the other set
     */
    public void addAll(OrderedSet<E> b) {
        OrderedIterator bIterator = b.orderedIterator();
        // TODO : DONE
        while (bIterator.hasNext()) {
            insert(bIterator.next());
        }
    }

    /**
     * Perform set intersection on this set and the given set.
     * (Retain only elements of this set that are also present in other set).
     * @param b the other set
     */
    public void retainAll(OrderedSet<E> b) {
        OrderedIterator aIterator = this.orderedIterator();

        // TODO : DONE
        E retainedValue;
        //while the iterator has a next value 
        while (aIterator.hasNext()) {
            //set the retainedValue equal to aIterators next value 
            retainedValue = aIterator.next();
            //if the iterator does not contain the retainedValue
            if (!b.contains(retainedValue)) {
                //erase the reatined value 
                erase(retainedValue);
            }
        }

    }

    /**
     * Perform set difference on this set and the given set.
     * (Remove elements from this set that are contained in the other set).
     * @param b the other set
     */
    public void removeAll(OrderedSet<E> b) {
        OrderedIterator bIterator = b.orderedIterator();

        // TODO : DONE
        E removedValue;
        boolean found = bIterator.hasNext();
        while (bIterator.hasNext()) {
            //remove all the items within the list
            this.erase(bIterator.next());
        }
    }

    /**
     * Return an Iterator that starts at the first element of the set.
     * @return an Iterator for this set
     */
    public OrderedSet<E>.OrderedIterator orderedIterator() {
        return new OrderedIterator();
    }

    /**
     * Returns the first element in the set. 
     * @return the first element in the set
     */
    public E first() {
        // TODO : DONE
        return this.orderedIterator().next();
    }

    /**
     * Returns the last element in the set.
     * @return the last element in the set
     */
    public E last() {
        // TODO : DONE
        return this.orderedIterator().prev();
    }

    // * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *

    /**
     * Inner class representing linked list node.
     */
    private class Elem {
        private E info;
        private Elem prev, next;

        public Elem() {
            this.prev = null;
            this.next = null;
        }
    }

    // * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *

    /**
     * Inner class representing OrderedIterator.
     * For more info see: https://docs.oracle.com/javase/7/docs/api/java/util/ListIterator.html
     */
    public class OrderedIterator {
        /* Iterator lives "in-between" elements */
        private Elem nextElem;
        private Elem prevElem;

        /**
         * Constructs a new Iterator for this set, starting from beginning. 
         */
        private OrderedIterator() {
            this.nextElem = head.next;
            this.prevElem = tail.prev;
        }

        /**
         * Returns the data from next element in the set.
         * @return the data from next element in the set
         */
        public E next() throws NoSuchElementException {
            // TODO : DONE
           
            Elem currentList = nextElem;
            Elem currentTail = tail;

            if (currentList == currentTail) {
                throw new NoSuchElementException("No next element found");
            } else {
                currentList = nextElem;
                E currentValue = currentList.info;
                prevElem = nextElem;
                nextElem = nextElem.next;
                return currentValue;
            }


        }

        /**
         * Returns the data from previous element in the set.
         * @return the data from previous element in the set
         */
        public E prev() throws NoSuchElementException {
            // TODO : DONE
            Elem tempPreviousList = this.prevElem;
            Elem newPreviousElement = this.prevElem;
            String str = "No Previous Element found";
            Elem noElementFound = head;
            if (tempPreviousList.equals(noElementFound)) {
                throw new NoSuchElementException(str);
            } else {
            E tempValue = newPreviousElement.info;
            this.nextElem = this.prevElem;
            this.prevElem = this.prevElem.prev;
            return tempValue;
            }
            
        }

        /**
         * Returns a boolean representing if another element after this one.
         * @return true if more elements, false otherwise.
         */
        public boolean hasNext() {
            // TODO : DONE
            boolean elementFound = true;
            boolean elementNotFound = false;
            if (nextElem != tail) {
                return elementFound;
            }
            return elementNotFound;
        }

        /**
         * Returns a boolean representing if another element before this one.
         * @return true if more elements, false otherwise
         */
        public boolean hasPrev() {
            // TODO : DONE
            boolean elementFound = true;
            boolean elementNotFound = false;
            if (this.prevElem != head) {
                return elementFound;
            }
            return elementNotFound;
        }

                /**
        * Equals method override.
        * @param o the object being compared to
        */
        @Override
        @SuppressWarnings("unchecked")
        public boolean equals(Object o) {
            if (!(o instanceof OrderedSet<?>.OrderedIterator)) {
                return false;
            }

            OrderedIterator otherIterator = (OrderedIterator) o;
            // TODO : DONE

            Elem tempNextElem = this.nextElem;
            Elem tempPreviousList = this.prevElem;
            boolean elementFound = true;
            boolean elementNotFound = false;
            if (tempNextElem == otherIterator.nextElem && tempPreviousList == otherIterator.prevElem) {
                //return true
                return elementFound;
                //else return false
            } else {
                return elementNotFound;
            }
        }

    }
    
}
