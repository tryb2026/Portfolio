/** CS515 Assignment 10L AVLSet.java

 Name: Timothy Rybecky

 Section: 2

 Date: 11/13/2022

 Collaboration Declaration:

 Collaboration: <anyone who may have helped that wasn’t an instructor or TA>

 */
package Set;

public class AVLSet {
    Elem _root;
    int _size;
    private int height;

    public AVLSet() {
        _root = null;
        _size = 0;
    }
    //==================================================================================================================
    public AVLSet(AVLSet rhs) {
        _root = copyCode(rhs._root);
    }
    //==================================================================================================================
    // single right rotation
    public Elem rotateRight(Elem node) {
        // TODO : Implement
        // Make sure you return the new root of the rotated subtree
        //creating the new root to the left most subtree
        Elem leftChildRoot = node.left;
        //setting the left most node to the leftRoots right child node
        node.left = leftChildRoot.right;
        //setting the right root to the current root
        leftChildRoot.right = node;
        //setting the trees height
        node.height = findMax(height(node.right), height(node.left)) + 1;
        //setting the roots height
        leftChildRoot.height = findMax(height(leftChildRoot.right), height(leftChildRoot.left)) + 1;
        //return the childRoot
        return leftChildRoot;
    }
    //==================================================================================================================
    // single left rotation
    public Elem rotateLeft(Elem node) {
        // TODO : Implement
        // Make sure you return the new root of the rotated subtree
        Elem rightChildRoot = node.right;
        //set the right child node to the lefts most child node
        node.right = rightChildRoot.left;
        //set the left most node equal to the current nodes value
        rightChildRoot.left = node;
        //calculate the current nodes height using findMax() and height() method
        node.height = findMax(height(node.left), height(node.right)) + 1;
        //find the rightChilds height by using the same findMax() and height() methods
        rightChildRoot.height = findMax(height(rightChildRoot.left), height(rightChildRoot.right)) + 1;
        //returning the new rightChildRoot
        return rightChildRoot;
    }
    //==================================================================================================================
    // double right rotation
    public Elem doubleRotateRight(Elem node) {
        // TODO : Implement
        // Make sure you return the new root of the rotated subtree
        //creating the new root of the rotated subtree to the left most node in the tree
        node.left = rotateLeft(node.left);
        //returning the root of the rotated subtree
        return rotateRight(node);

    }
    //==================================================================================================================
    // double left rotation
    public Elem doubleRotateLeft(Elem node) {
        // TODO : Implement
        // Make sure you return the new root of the rotated subtree
        //TODO : return the new root of the rotated subtree
        //set the root of the rotated subtree
        node.right = rotateRight(node.right);
        //return the new root of the rotated subtree
        return rotateLeft(node);
    }
    //==================================================================================================================

    // insert an element
    public void insert(int x) {
        _root = insert(x, _root);
    }

    // helper method for recusively insertion
    public Elem insert(int x, Elem node) {
        if (node == null) {
            node = new Elem(x, null, null, 0);
            _size++;
        }
        // move to left
        if (x < node.info) {
            node.left = insert(x, node.left);
            if (height(node.left) - height(node.right) == 2)
                if (x < node.left.info)
                    node = rotateRight(node);
                else
                    node = doubleRotateRight(node);
        }
        // move to right
        else if (x > node.info) {
            node.right = insert(x, node.right);
            if (height(node.right) - height(node.left) == 2)
                if (x > node.right.info)
                    node = rotateLeft(node);
                else
                    node = doubleRotateLeft(node);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1; // update height
        return node;
    }

    // remove an element
    public void erase(int x) {
        _root = erase(x, _root);
    }

    // helper method for recusive removal
    public Elem erase(int x, Elem node) {
        if (node == null) // item not found
            return null;
        else if (x < node.info) // move to left branch; erase recursively
            node.left = erase(x, node.left);
        else if (x > node.info) // move to right branch; erase recursively
            node.right = erase(x, node.right);
        else { // found and remove
            if (node.left != null && node.right != null) { // have two children
                node.info = findMin(node.right).info; // swap the info of the mininum node in the left subtree to
                // current node
                node.right = erase(node.info, node.right); // then remove the mininum node in the right subtree
            } else { // one child or none delete right here
                Elem tmp = node;
                node = node.left != null ? node.left : node.right;
                _size--;
            }
        }

        // must check all node from the delete point to root and balance ALL are out of
        // balance
        if (node != null) { // node is not null
            if (height(node.left) - height(node.right) == 2) { // calculate load factor
                if (height(node.left.left) >= height(node.left.right)) // outside case
                    node = rotateRight(node);
                else // inside case
                    node = doubleRotateRight(node);
            }

            if (height(node.left) - height(node.right) == -2) { // calculate load factor
                if (height(node.right.right) >= height(node.right.left)) // outside case
                    node = rotateLeft(node);
                else // inside case
                    node = doubleRotateLeft(node);
            }
            node.height = Math.max(height(node.left), height(node.right)) + 1; // update height
        }
        return node;
    }

    // return the address of the minimum node in the tree
    public Elem findMin(Elem node) {
        if (node == null)
            return node;
        while (node.left != null) // move to the leftmost node
            node = node.left;
        return node;
    }
    //added to find the max height
    int findMax(int x, int y) {
        return (x > y) ? x : y;
    }

    // return the height of a node
    public int height(Elem node) {
        return node == null ? -1 : node.height;
    }

    // return size of the set elements
    public int size() {
        return _size;
    }

    // common copy code for copying a tree recursively
    //==================================================================================================================
    public Elem copyCode(Elem node) {
        if (node != null) {
            return new Elem(node.info, copyCode(node.left), copyCode(node.right), node.height);
        }
        return null;
    }
    //==================================================================================================================
    // print tree "laying down"
    public void printTree() {
        printTree(0, _root);
    }

    // output the structure of tree. The tree is output as "lying down"
    // in which root is the LEFT most node.
    public void printTree(int level, Elem node) {
        int i;
        if (node != null) {
            printTree(level + 1, node.right);
            for (i = 0; i < level; i++)
                System.out.print('\t');
            System.out.println(node.info + "(" + node.height + ")");
            printTree(level + 1, node.left);
        }
    }

    private class Elem {
        int info;
        Elem left;
        Elem right;
        int height;

        public Elem(int info, Elem left, Elem right, int height) {
            this.info = info;
            this.left = left;
            this.right = right;
            this.height = height;
        }
    }
}