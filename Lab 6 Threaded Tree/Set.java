/** CS515 Lab 6L

File: Set.java

Name: Timothy (Tim) Rybecky

Section: X

Date: 3/19/23

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <none>

*/
package set;

import java.util.Queue;

public class Set<T extends Comparable<T>> {
    private Elem _root;
    private int _size;

    public Set() {
        _size = 0;
        // create a dummy root node
        _root = new Elem();
        _root.left = _root; // empty tree
        _root.right = null;
        _root.rightThread = false;
    }

    public boolean insert(T v) {
        if (_root.left == _root) {
            _root.left = createLeaf(v, null, _root);
            _size++;
            return true;
        }
        if (insert(_root.left, v, _root)) {
            _size++;
            return true;
        }
        return false;
    }

    private boolean insert(Elem cur, T value, Elem lastLeft) {
        if (value.equals(cur.info)) {
            return false;
        }
        // insert at left
        if (value.compareTo(cur.info) < 0) {
            if (cur.left == null) {
                cur.left = createLeaf(value, null, cur);
                return true;
            }
            // Else continue down the tree
            return insert(cur.left, value, cur);
        }
        // insert at right
        if (!cur.rightThread) {
            // Continue down the tree
            return insert(cur.right, value, lastLeft);
        } else { // current's right is a thread; add a new node
            cur.rightThread = false;
            cur.right = createLeaf(value, null, lastLeft);
            return true;
        }
    }

    Elem leftMost(Elem root) {
        root = _root;
        if (root == null) {
            return null;
        }
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    Elem rightMost(Elem root) {
        root = _root;
        if (root == null) {
            return null;
        }
        while (root.right != null) {
            root = root.right;
        }
        return root;
    }

    private Elem createLeaf(T value, Elem left, Elem right) {
        Elem cur = new Elem();
        cur.info = value;
        cur.left = left;
        cur.right = right;
        cur.rightThread = true;
        return cur;
    }

    public String breadthFirst() {
        return calculatebreadthFrist();
    }

    private String calculatebreadthFrist() {
        Queue<Elem> q = new java.util.LinkedList<Elem>();
        Elem lRoot = _root.left;
        String str = emptyString();
        q.add(lRoot);
        while (!q.isEmpty()) {
            Elem root = q.remove();
            Elem leftRoot = root.left;
            Elem rightRoot = root.right;
            str += root.info + emptySpaceString();
            if (root.left != nullRoot()) {
                q.add(leftRoot);
            }
            if (!root.rightThread) {
                q.add(rightRoot);
            }
        }
        return str;
    }

    public String depthFirstInOrder() {
        return calculateDepthFirst();
    }

    private String calculateDepthFirst() {
        String str = emptySpaceString();
        Elem root = leftRoot();
        while (root.right != nullRoot()) {
            while (root.left != nullRoot()) {
                root = root.left;
            }
            if (str.equals(emptyString())) {
                str += root.info;
            } else {
                str += emptySpaceString() + root.info;
            }
            while (root.right != nullRoot() && root.rightThread) {
                root = root.right;
                if (root.info != nullRoot()) {
                    str += emptySpaceString() + root.info;
                }
            }
            if (root.right != nullRoot()) {
                root = root.right;
            }
        }
        return str;
    }

    private Elem nullRoot() {
        Elem root = null;
        return root;
    }

    private Elem rightRoot() {
        Elem root = _root.right;
        return root;
    }

    private Elem leftRoot() {
        Elem root = _root.left;
        return root;
    }

    private String emptyString() {
        return "";
    }

    private String emptySpaceString() {
        return " ";
    }

    public int size() {
        return this._size;
    }

    public int height() {
        // TODO : implement
        return calculateInitialHeight();
    }

    private int calculateInitialHeight() {
        Elem lRoot = leftRoot();
        Elem root = _root;
        if (lRoot != root) {
            return height(lRoot);
        } else {
            return emptyHeight();
        }
    }

    private int emptyHeight() {
        int empty = 0;
        return empty;
    }

    private int negativeHeight() {
        int height = -1;
        return height;
    }

    private int positiveHeight() {
        int height = 1;
        return height;
    }

    // Post order traversal height of the tree
    public int height(Elem p) {
        // TODO : implement
        return calculateHeight(p);
    }

    private int calculateHeight(Elem root) {
        if (root == nullRoot()) {
            return negativeHeight();
        }
        int height = height(root.left);
        int t;
        if (root.rightThread) {
            t = emptyHeight();
        } else {
            t = height(root.right);
        }
        if (height >= t) {
            height = height + positiveHeight();
            return height;
        }
        return ++t;
    }

    // output the structure of tree. The tree is output as "lying down"
    // in which _root is the LEFT most Elem.
    public void printTree(int level, Elem p) {
        int i;
        if (p != null) {
            if (p.right != null && !p.rightThread) {
                printTree(level + 1, p.right);
            }
            for (i = 0; i < level; i++) {
                System.out.print("\t");
            }
            System.out.println(p.info);
            printTree(level + 1, p.left);
        }
    }

    // outputs information in tree in in order traversal order
    public void dump() {
        if (this._size != 0) { // tree non-empty
            printTree(0, _root.left); // print tree structure
        }
    }

    private class Elem {
        T info;
        Elem left;
        Elem right;
        boolean rightThread;

        public Elem() {
            left = null;
            right = null;
            rightThread = false;
        }
    }
}