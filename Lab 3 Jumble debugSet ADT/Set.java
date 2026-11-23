


package set;

/**
 * Set implemented with doubly linked list and sentinel head & tail.
 * @param <T> the type being stored in the set
 */
public class Set<T extends Comparable<T>> {

    private Elem head, tail;
    private int size;

    /**
     * Constructs an empty set.
     */
    public Set() {
        this.head = new Elem();
        this.tail = new Elem();

        this.head.prev = null;
        this.head.next = this.tail;
        this.tail.prev = this.head;
        this.tail.next = null;

        this.size = 0;
    }

    /**
     * Copy constructor.
     * @param s the set to be copied
     */
    public Set(Set<T> s) {
        // TODO : Implement
        this.head = new Elem();
        this.tail = new Elem();
        this.head.prev = null;
        this.head.next = this.tail;
        this.tail.prev = this.head;
        this.tail.next = null;
        this.size = 0;
        Elem t = s.head.next;
        while (!t.equals(s.tail)) {
            this.insert(t.info);
            t = t.next;
        }
    }

    /**
     * Inserts an element and keeps the list sorted.
     * @param value the element to be added
     */
    public void insert(T value) {
        // TODO : Completed
        //creating a temp key variable 
       
        Elem currentList = new Elem();
        //sets the initial value to size
        currentList.info = value;
        Elem tempNextHead = this.head.next;
        Elem currentTail = this.tail;
        //checks whether the values insert correct values
        while (!tempNextHead.equals(currentTail) && (Integer) tempNextHead.info < (Integer) currentList.info) {
            //sets the
            tempNextHead = tempNextHead.next;
        }
        //checks for the correct tail values
        if (tempNextHead == currentTail || currentList.info.compareTo(tempNextHead.info) != 0) {
            tempNextHead.prev.next = currentList;
            currentList.prev = tempNextHead.prev;
            currentList.next = tempNextHead;
            tempNextHead.prev = currentList;
            this.size++;
        } else {
            currentList = null;
        }
    }
      

    /**
     * Returns whether or not a given element is found in the set.
     * @param value the element being searched for
     * @return true if element found; false otherwise
     */
    public boolean find(T value) {
        // TODO : Implement

        Elem tempNextHeadKey = this.head.next;
        Elem nullElement = null;
        Elem tempCurrentTail = this.tail;
        boolean foundElement = true;
        boolean elementNotFound = false;
        //while the temp heads next is not equal to the current tail value 
        while (!tempNextHeadKey.equals(tempCurrentTail)) {
            //check if hte temp heads next info is equal to null and if value is null
            if (tempNextHeadKey.info == nullElement && value == nullElement) {
                //return true
                return foundElement;
                //else if check if the temp heads next key's info is not equal to null and if the temp heads next key is equal to value 
            } else if (tempNextHeadKey.info != nullElement && tempNextHeadKey.info.equals(value)) {
                //return true
                return foundElement;
            } else {
                //else set the heads next key equal to the next element 
            tempNextHeadKey = tempNextHeadKey.next;
            }
        }
        return elementNotFound;

    }

    /**
     * Removes an element from the set if found.
     * @param value the element to be removed
     */
    public void erase(T value) {
        // TODO : Completed
        Elem tempCurrentHeadNext = this.head.next;
        Elem tempCurrentTail = this.tail;
        Elem currentEmptyElement = null;
        while (!tempCurrentHeadNext.equals(tempCurrentTail)) {
            if (tempCurrentHeadNext.info != currentEmptyElement && tempCurrentHeadNext.info.equals(value)) {
                tempCurrentHeadNext.prev.next = tempCurrentHeadNext.next;
                tempCurrentHeadNext.next.prev = tempCurrentHeadNext.prev;
                tempCurrentHeadNext.prev = currentEmptyElement;
                tempCurrentHeadNext.next = currentEmptyElement;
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
        // TODO : Implement
        this.head.next = this.tail;
        this.tail.prev = this.head;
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
        if (!(o instanceof Set)) {
            return false;
        }  
        Set<T> otherSet = (Set<T>) o;

        // TODO : Completed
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
     * Inner class representing linked list node
     */
    private class Elem {
        private T info;
        private Elem prev, next;

        public Elem() {
            this.prev = null;
            this.next = null;
        }

    }
    
}