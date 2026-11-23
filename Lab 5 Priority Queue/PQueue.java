
/** CS515 Lab 5L

File: PQueue.java

Name: Timothy (Tim) Rybecky

Section: 

Date: 3/9/2023

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <none>

*/

package PQueue;

import java.lang.reflect.Array;

public class PQueue<T extends Comparable<T>> {
    int _size;
    T[] _array;

    // construct an empty binary heap.
    @SuppressWarnings("unchecked")
    public PQueue(Class<T> classRef, int capacity) { 
        _array = (T[]) Array.newInstance(classRef, capacity + 1);
        //TODO : Implement
        _size = 0;
    }

    // construct a binary heap from an array of element
    // assume the array size is smaller than capacity
    @SuppressWarnings("unchecked")
    public PQueue(Class<T> classRef, int capacity, T[] items){
        _array = (T[]) Array.newInstance(classRef, capacity + 1);
        //TODO: Implement
        _size = items.length;
        _array = items;
        boolean heapCreated = false;
        T tempSize;
        int totalArray = _array.length - 1;
        int initialValue = 0;
        int secondValue = 1;


    
        while(!heapCreated) {
            heapCreated = true;
            for (int tempValue = initialValue; tempValue < totalArray; tempValue++) {
                int total = tempValue + secondValue;
                if (_array[tempValue].compareTo(_array[total]) > initialValue) {
                    tempSize = _array[tempValue];
                    _array[tempValue] = _array[total];
                    _array[total] = tempSize;
                    heapCreated = false;
                }
            }
        }
    }


    /**
     * 
     * @param i
     * @return
     */
    private int findParent(int parent){

        int initialValue = 0;
        int endValue = 2;
        assert parent >= initialValue;
        return parent / endValue;
    }

    private int findLeftValue(int parent){
        int initialValue = 0;
        int endValue = 2;
        assert parent >= initialValue;
        return endValue * parent;
    }

    private int findRightValue(int i){
        assert i >= 0;
        return 2*i + 1;
    }

    


    // insert item into the priority queue; duplicates are allowed.
    public void insert(T x){
        //TODO: Implement

        _array[_size] = x;
        //set tempSize equal to the size of the array
        int initialSize = this._size;
        //check if the size is greater than 0
        while(compareGreaterValues(findParent(initialSize), initialSize) )
        {
            swapHelper(findParent(initialSize), initialSize);
            initialSize = findParent(initialSize);
        }
        _size++;
    }
    

    // return the smallest item in the priority queue.
    public T findMin(){
        return _array[0]; //TODO: Implement
    }

    // remove the smallest item from the priority queue
    // throw UnderflowException if empty.
    public void deleteMin(){
        //TODO: Implement

    T tempSize = _array[0];
    swapHelper(0 , _size - 1);
    _size--;
    _array[_size] = null;
    moveDown(0);
    

    }

    // return queue size
    public int size() {
        return _size; //TODO: Implement
    }

    // test if the priority queue is logically empty.
    // return true if empty, false otherwise.
    public boolean isEmpty(){
        return _size == 0; //TODO: Implement
    }

    // private method to move up the last item in the heap.
    private void moveUp(){
        //TODO: Implement
    }


    // Establish heap-order property from an arbitrary
    // arrangement of items. Runs in linear time.
    private void buildHeap(){
        //TODO: Implement
        int initialValue = 0;
        int endValue = 2;
        for (int buildHeap = _size / endValue; buildHeap >= initialValue && _size > initialValue; buildHeap--) {
            moveDown(buildHeap);
        }
    }

    // private method to move down in the heap.
    // curIndex is the index at which the move down begins.
     private void moveDown(int curIndex){
        //TODO: Implement 
        int value = curIndex;
        if(findLeftValue(curIndex) < size() && compareGreaterValues(value, findLeftValue(curIndex))) {
            value = findLeftValue(curIndex);
        }
        if(findRightValue(curIndex) < size() && compareGreaterValues(value, findRightValue(curIndex))) {
            value = findRightValue(curIndex);
        }

            if(value != curIndex){
                swapHelper(value,curIndex);
                moveDown(value);
            }
    }

    private void moveDownHelper (int curIndex) {
        int value = curIndex; 
        if (value != curIndex){
            swapHelper(value, curIndex);
            moveDown(value);
        }
    }


    private boolean compareGreaterValues(int greatValue,int greatValueTwo){
        return _array[greatValue].compareTo(_array[greatValueTwo]) > 0;
    }

    private void swapHelper(int i , int j){
        assert i < _array.length;
        assert j < _array.length;
        assert (i|j) >= 0 ;
        T dummy = _array[i];
        _array[i] = _array[j];
        _array[j] = dummy;

    }
}
