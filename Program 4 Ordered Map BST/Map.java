

/** CS515 Assignment 4P

Name: Timothy (Tim) Rybecky

Section: 1

Date: 3/2/2023

Collaboration Declaration: NONE

Collaboration: <NONE>

*/

public class Map implements Cloneable {

    private class Elem {
        String key;
        String value;
        Elem left;
        Elem right;
    }

    private Elem _root;
    private int _size;

    public Map() {
        _root = new Elem();
        _root.left = _root;
        _root.right = null;
        _size = 0;
    }

    public Map(Map v) {

        if (v._root == v._root.left) {
            _root = new Elem();
            _root.left = _root;
            _root.right = null;
            _size = 0;
        } else {
            _root = new Elem();
            _root.left = _root;
            _root.right = null;
            _root.left = copyTree(v._root.left);
            _size = v._size;
        }
    }

    private Elem copyTree(Elem origRoot) {
        if (origRoot == null) {
            return null;
        } else {
            Elem newRoot = new Elem();
            newRoot.key = origRoot.key;
            newRoot.value = origRoot.value;
            newRoot.left = copyTree(origRoot.left);
            newRoot.right = copyTree(origRoot.right);
            return newRoot;
        }
    }

    public boolean insert(String k, String v) {
        //To Be Implemented
        Elem e = new Elem();
        Elem leftRoot = _root.left;
        e.key = k;
        e.value = v;
        boolean insertedCorrectNode = true;
        boolean insertFailed = false;
        int initialSize = this._size;
        int baseCase = 0;
        if (initialSize <= baseCase) {
            _root.left = e;
            _size++;
            return insertedCorrectNode;
        } else if (!containsKey(k)) {
            return find(e, leftRoot);
        } else {
            return insertFailed;
        }
    }

    private boolean find (Elem key, Elem node) {
        boolean insertedCorrectly = true;
        boolean insertedIncorrectly = false;
        Elem empty = null;
        int baseCase = 0;
        if (key.key.compareTo(node.key) < baseCase) {
            if (node.left == empty) {
                this._size++;
                node.left = key;
                return insertedCorrectly;
            } else {
            node = node.left;
            return find(key, node);
            }
        } else if (key.key.compareTo(node.key) > baseCase) {
            if (node.right == empty) {
                this._size++;
                node.right = key;
                return insertedCorrectly;
            } else {
            node = node.right;
            return find(key, node);
            }
        } else {
        return insertedIncorrectly;
        }
    }

    


    public boolean erase(String k) {
        //To Be Implemented
        if (!containsKey(k)) {
            return false;
        } else if (_root.left ==  _root) {
            return false;
        } else {
            Elem parent = _root;
            Elem current = _root.left;
            while (true) {
                if (k.compareTo(current.key) < 0) {
                    if (current.left == null) {
                        return false;
                    } else {
                        parent = current;
                        current = current.left;
                    }
                } else if (k.compareTo(current.key) > 0) {
                    if (current.right == null) {
                        return false;
                    } else {
                        parent = current;
                        current = current.right;
                    }
                } else {
                    if (current.right == null && current.left == null) {
                        if (current == _root.left) {
                            _root.left = _root;
                        } else if (parent.left == current) {
                            parent.left = null;
                        } else {
                            parent.right = null;
                        }
                        _size--;
                        return true;
                    } else if (current.left == null) {
                        if (parent.left == current) {
                            parent.left = current.right;
                        } else {
                            parent.right = current.right;
                        }
                        _size--;
                        return true;
                    } else if (current.right == null) {
                        if (parent.left == current) {
                            parent.left = current.left;
                        } else {
                            parent.right = current.left;
                        }
                        _size--;
                        return true;
                    } else {
                        Elem cur = current.right;
                        Elem par = current;
                        if (cur.left != null) {
                            par = cur;
                            cur = cur.left;
                        }
                        current.key = cur.key;
                        current.value = cur.value;
                        if (par.left == cur) {
                            par.left = cur.right;
                        } else {
                            par.right = cur.right;
                        }
                        _size--;
                        return true;
                    }
                }
            }
        }
    }

	public void clear() {
        //To Be Implemented
        
        _root.left = _root;
        _size = 0;
    }

    

    public boolean isEmpty() {
        //To Be Implemented
        boolean isEmpty = true;
        boolean isNotEmpty = false;
        int baseCase = 0;
        int size = this._size;
        if (_size == 0) {
            return true;
        }
        return false;
        
    }

    public int size() {
       //To Be Implemented
       return _size;
    }

    @SuppressWarnings("unchecked")
    public String get(Object k) {
        //To Be Implemented
        Elem current = this._root.left;
        if (!(k instanceof String)) {
            return null;
        } else if (current.key == null) {
            return null;
        } else {
            String str = k.toString();
            return getCurrentString(str, current);
        }

    }

    public String getCurrentString (String s, Elem g) {

        if (g == null) {
            return null;
        } else {
            if (g.key.compareTo(s) > 0) {
                return getCurrentString(s, g.left);
            } else if (g.key.compareTo(s) < 0) {
                return getCurrentString(s, g.right);
            }
        }
        return g.value;


    }

    public String replace(String key, String val) {
        //To Be Implemented
        Elem root = this._root.left;
        if (root.key == null) {
            return null;
        } else {
            return findRightAndLeftReplaceValues(key, val, root);
        }
        

    }

    private String findRightAndLeftReplaceValues(String k, String v, Elem compare) {
        if (compare == null) {
            return null;
        }
        if (compare.key.compareTo(k) > 0) {
            return findRightAndLeftReplaceValues(k, v, compare.left);
        } else if (compare.key.compareTo(k) < 0) {
            return findRightAndLeftReplaceValues(k, v, compare.right);
        } else {
            String str = compare.value;
            compare.value = v;
            return str;
        }
    }

    boolean containsKey(String k) {
        //contained is used to find the overall contained value if the left child is the root node
        boolean contained = findContained(k, _root.left);
        //emptyElem calls the isEmpty() method
        boolean emptyElem = isEmpty();
        
        boolean isNotContained = false;
        boolean containedInKey = true;
        boolean notContainedInKey = false;
        if (isEmpty()) {
            return false;
        }
        return findContained(k, _root.left);
    }

    private boolean findContained(String k, Elem v) {
        Elem emptyElem = null;
        boolean contained = true;
        boolean notContained = false;
        if (v == emptyElem) {
            return notContained;
        } else if (v.key.equals(k)) {
            return contained;
        } else if (v.key.compareTo(k) > 0) {
            v = v.left;
            return findContained(k, v);
        } else if (v.key.compareTo(k) < 0) {
            v = v.right;
            return findContained(k, v);
        } else {
            return notContained;
        }
    }

    String getorDefault(String key, String defaultValue) {
        //To Be Implemented
        String current = defaultValue;
        if (containsKey(key)) {
            return get(key);
        }
        return defaultValue;
    }

    String insertIfAbsent(String key, String value) {
        //To Be Implemented
        Elem root = this._root;
        Elem leftRoot = this._root.left;
        Elem nullRoot = null;
        while (leftRoot != nullRoot) {
            root = leftRoot;
            if (key.compareTo(leftRoot.key) < 0) {
                leftRoot = root.left;
            } else if (key.compareTo(leftRoot.key) > 0) {
                leftRoot = leftRoot.right;
            } else {
                if (leftRoot.value != null) {
                    return leftRoot.value;
                } else {
                    leftRoot.value = value;
                    return null;
                }
            }
        }
        Elem temp = new Elem();
        temp.value = value;
        temp.key = key;
        temp.left = null;
        temp.right = null;
        if (root == _root) {
            leftRoot = temp;
        } else if (key.compareTo(root.key) < 0) {
            root.left = temp;
        } else {
            root.right = temp;
        }
        _size++;
        return null;
    }

    @Override
    public Object clone() {
        //To Be Implemented
        return new Map(this);
    }

    private void printTree(int level, Elem p, StringBuilder res) {
        int i;
        if (p != null ) {
            printTree(level+1, p.right, res);
            for(i=0;i<level;i++) {
                res.append("\t");;
            }
            res.append(p.key).append(" ").append(p.value).append("\n");
            printTree(level+1, p.left, res);
        }
    }

    @Override
    public String toString() {
        if (_root == _root.left) {
            return "";
        }
        StringBuilder res = new StringBuilder();
        printTree(0, _root.left, res);
        return res.toString();
    }
}