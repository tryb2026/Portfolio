
/**
 * CS515 Assignment 8P UnorderedMap.java
 * Name: Tim Rybecky
 * Section: 2
 * Date: 10/27/2022
 * Collaboration Declaration:
 * Collaboration: 
 */

import java.sql.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

import static java.util.Objects.hash;

public class UnorderedMap<KEY, T> {
    final int INIT_SIZE = 101;

    class Entry{
        KEY key;
        T data;
        Entry next;

        Entry() {
            next = null;
        }

        Entry(KEY newKey, T newData, Entry newNext) {
            key = newKey;
            data = newData;
            next = newNext;
        }
    }

    private ArrayList<Entry> table; // each table index has a linked list of Entries.
    private int tablesize;  // table size
    private int entrysize;  // total number of entries

    // Internal method to test if a positive number is prime (not efficient)
    private boolean isPrime( int n ){
        if( n == 2 || n == 3 )
            return true;
        if( n == 1 || n % 2 == 0 )
            return false;
        for( int i = 3; i * i <= n; i += 2 )
            if( n % i == 0 )
                return false;
        return true;
    }

    // Internal method to return a prime number at least as large as n.
    // Assumes n > 0.
    private int nextPrime( int n ){
        if( n % 2 == 0 )
            n++;
        for( ; !isPrime( n ); n += 2 )
            ;
        return n;
    }

    // Constructs an empty unordered_map object, containing no elements and with a entry size of zero
    // Notice the hash table with a default size 101 is constructed but empty.
    public UnorderedMap() {
        //set the table equal to the initial size
        this.table = new ArrayList<>(INIT_SIZE);
        //set the entrysize to 0
        this.entrysize = 0;
        //set the tablesize equal to the initial size
        this.tablesize = INIT_SIZE;
        //loop through until the currentIndex is less than the tablesize and increment currentIndex
        for (int currentIndex = 0; currentIndex < tablesize; currentIndex++) {
            //add the currentIndex into the table
            table.add(currentIndex, null);
        }
    }

    // Copy constructor The object is initialized to have the same contents and properties as the UnorderedMap object rhs.
    UnorderedMap(UnorderedMap<KEY, T> rhs) {
        //set the table size equal to its copy
        this.tablesize = rhs.tablesize;
        //set entrysize equal to zero
        this.entrysize = 0;
        //create a new table of an array list with tablesizes values
        table = new ArrayList<>(tablesize);


        for (int currentIndex = 0; currentIndex < tablesize; currentIndex++) {
            table.add(currentIndex, null);
        }
        //create a new iterator copy
        Iterator currenIterator = rhs.iterator();
        //create a new current entry
        Entry current;
        //while currentIterator has a value 
        while (currenIterator.hasNext()) {
            //set the current entry to the currentIterators next value 
            current = currenIterator.next();
            //put the current key and the current data in the table 
            this.put(current.key, current.data);
        }
    }


    // A simple forward iterator. The order of iterator is not specified.
    class Iterator {
        public Iterator() {

        }

        public Iterator(Entry cur) {
            _cur = cur;
        }

        public boolean hasNext() {
            return (_cur != null);
        }

        public Entry next() {
            //DONE
            //create a current entry set to the current entry value 
            Entry current = this._cur;
            //if the currents next value is null
            if (_cur.next == null) {
                //create a new temporary current Index set to the currents key + 1
                int currentIndex = getIndex(_cur.key) + 1;
                //while the current index is less than the table size and the tables current index is null
                while (currentIndex < tablesize && table.get(currentIndex) == null) {
                    //increment currentIndex by one
                    currentIndex++;
                }
                //if the current Index is greater than or equal to the table size 
                if (currentIndex >= tablesize) {
                    //set the current value equal to null
                    _cur = null;
                } else {
                    //set the current table equal to the currentIndex
                    _cur = table.get(currentIndex);
                }
            } else {
                //else set the current value equal to the currents next value 
                this._cur = this._cur.next;
            }
            //return the current Entry
            return current;
        }


        @Override
        public boolean equals(Object ob) {
            //DONE
            //create a new iterator containing ob
            Iterator currentIterator = (Iterator) ob;
            //return _cur is equal to the currentIterators current value 
            return this._cur == currentIterator._cur;
        }

        private Entry _cur;
    }

    // Returns an iterator at the first element in the UnorderedMap container
    // Note that an UnorderedMap object makes no guarantees on which specific element is considered its first element.
    // But, in any case, the range that goes from its begin to its end covers all the elements in the container.
    Iterator iterator() {
        //create a currentIndex and set equal to zero
        int currentIndex = 0;
        //while the current index is less than the table size and the tables currentIndex value is null
        while (currentIndex < tablesize && table.get(currentIndex) == null) {
            //increase current index by one 
            currentIndex++;
        }
        //if the current index is equal to the table size 
        if (currentIndex == tablesize) {
            //return null
            return null;
        } else {
            //else return the new iterator 
            return new Iterator(table.get(currentIndex));
        }
    }

    private int getHash(KEY key) {
        return key.hashCode();
    }

    private int getIndex(KEY key) {
        int currentHashValue = getHash(key);
        int currentIndex = Math.floorMod(currentHashValue, tablesize);
        return currentIndex;
    }



    // Inserts new elements in the unordered_map.
    // Each element is inserted only if its key is not equivalent to the key of any other element already in the container
    // (keys in an UnorderedMap are unique). function returns true if new element is inserted, false otherwise.
    boolean put(KEY key, T val) {

        boolean cont = true;
        boolean end = false;
        //if the entry size is greater than or equal to two rehash
        if (entrysize / tablesize >= 2) {
            rehash();
        }
        //if the key is not contained within the given key
        if (!containsKey(key)) {
            //create a new current index and set it equal to the keys hashcode value
            int currentIndex = key.hashCode();
            //call upon math.floorMod to find the current index
            currentIndex = Math.floorMod(currentIndex, tablesize);
            //create a new entry to store the key values and table
            Entry put = new Entry(key, val, table.get(currentIndex));
            //set the table equal to the current index and the put values
            table.set(currentIndex, put);
            //increment entrysize
            entrysize++;
            //return true and continue through the looop
            return cont;
        } else {
            //return false
            return false;
        }
    }

    // Removes from the UnorderedMap container a single element
    // returns true if the element is erased, false otherwise
    boolean erase (KEY key) {
        //if the key is contained
        if (containsKey(key)) {
            //create a new current index equal to the keys index
            int currentIndex = getIndex(key);
            //create a new 
            Entry nextIndex = table.get(currentIndex);
            //if nextIndexes key equals the current key
            if (nextIndex.key.equals(key)) {
                //set the table equal to the current index and the nextIndexes next value 
                table.set(currentIndex, nextIndex.next);
                //decrement entrysize by one 
                entrysize--;
                boolean cont = true;
                //return true
                return cont;
            } else {
                //else if the nextIndexes key equals the current key
                if (nextIndex.key.equals(key)) {
                    //set the current index and the nextIndexes next table
                    table.set(currentIndex, nextIndex.next);
                    //decrement entrysize by one 
                    entrysize--;
                    boolean cont = true;
                    //return true
                    return cont;
                } else {
                    //else set nextIndex equal to the next value 
                nextIndex = nextIndex.next;
                }
            }

        }
    
        boolean end = false;
        //return false
        return end;
    }


    // Searches the container for an element with the given key and returns the associated Entry if found,
    // otherwise it returns null.
    private Entry getEntry(KEY key) {
        //create a current index with the keys value
        int currentIndex = getIndex(key);
        //create a new get Entry equal to the tables current index 
        Entry getEntry = table.get(currentIndex);
        //while get entry is not null
        while (getEntry != null) {
            //check if getEntries key is equal to key
            if (getEntry.key.equals(key)) {
                //return getEntry
                return getEntry;
                //else set getEntry equal to getEntries next value 
            } else {
            getEntry = getEntry.next;
            }
        }
        //if none of those conditions meet return null
        return null;
    }

    // Searches the container for an element with the given key and returns the associated value if found,
    // otherwise it returns null.
    T get(KEY key) {
        //create a new entry and set it to the current entrys key
        Entry getEntry = getEntry(key);
        //if get entry is null
        if (getEntry == null) {
            //return null
            return null;
        } else {
            //else return getEntries data
            return getEntry.data;
        }

    }

    // Searches the container for an element with the given key and returns true if found,
    // otherwise it returns null.
    boolean containsKey(KEY key) {
        //set the current index to the keys index
        int currentIndex = getIndex(key);
        //create a new contained entry set to the tables current index
        Entry containedEntry = table.get(currentIndex);
        //while containedEntry is not null check if its equal to the key
        while (containedEntry != null) {
            //if the contained entry is euqal to the key
            if (containedEntry.key.equals(key)) {
                boolean cont = true;
                return cont;
            }
            containedEntry = containedEntry.next;
        }
        boolean end = false;
        return end;
    }

    // Replaces the value for the specified key only if already mapped to a value. Returns the
    // prior value in that case. If it was not already mapped, returns false.
    T replace(KEY key, T val) {
        //if the key is contained inside the map
        if (containsKey(key)) {
            //create a new entry to get the current entry of key
            Entry replacedValue = getEntry(key);
            //create a new T to store the data of replacedValue
            T data = replacedValue.data;
            //set the replacedValue data equal to val
            replacedValue.data = val;
            //return data
            return data;
        }
        //return null
        return null;
    }

    // Returns the number of elements in the UnorderedMap container.
    int size(){ return entrysize; }

    // Returns the table size; included for verifying rehash operation.
    int tsize(){ return tablesize; }

    // double the hashtable when the load factor reaches 2.
    private void rehash() {
        //set tablesize to the prime value
        tablesize = nextPrime(tablesize * 2);
        //create a new array list to hold the Entries
        ArrayList<Entry> old = table;
        table = new ArrayList<>(Collections.nCopies(tablesize, null));
        //set entrysize to zero
        entrysize = 0;
        //loop through until the size is less than the old size and incremnt index by one
        for (int index = 0; index < old.size(); index++) {
            //create a new current entry and set it equal to the old values current index
            Entry currentEntry = old.get(index);
            //while current entry is not null
            while (currentEntry != null) {
                //put the keys and the data in the map
                put(currentEntry.key, currentEntry.data);
                //set the current entry to the next entry
                currentEntry = currentEntry.next;
            }
        }
    }
}
