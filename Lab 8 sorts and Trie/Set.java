
/** CS515 Lab 8L

 File: Set.java

 Name: Tim Rybecky

 Section: 2

 Date: 11/1/2022

 Collaboration Declaration:

 Lab Partner: <partner’s name from lab session number> or <none>

 Collaboration: <anyone who may have helped that was not the primary partner>

 */
public class Set {

    private final int ALPHABET_SIZE = 26;

    class TrieNode {

        TrieNode[] child;
        boolean isWord;

        public TrieNode() {
            isWord = false;
            child = new TrieNode[ALPHABET_SIZE]; // very space inefficient
        }
    }

    TrieNode _root = new TrieNode();
    int _size;

    public Set() {
        // TO IMPLEMENT
        TrieNode node = _root;
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            node.child[i] = null;
        }
        node.isWord = false;
    }

    // insert a key into the set
    // return false if key already exists; otherwise insert new key and return true
    public boolean insert(String key) {
        if (key == null | find(key) | key.length() == 0) {
            return false;
        } else {

            TrieNode tempNode = _root;
            for (int i = 0; i < key.length(); i++) {
                int indexedString = key.charAt(i) - 'a';
                if (tempNode.child[indexedString] == null) {
                    tempNode.child[indexedString] = new TrieNode();
                }
                    //populate the node
                    tempNode = tempNode.child[indexedString];
            }
            // increment size
            _size++;
            //set the node to true
            tempNode.isWord = true;
            //return true
            return true;
        }
    }

    // remove a key from the set
    // return false if the key doesn't exist; otherwise remove key and return true
    public boolean erase(String key) {
        // if the key is not the correct size
        if (key == null | key.length() == 0) {
            //return false
            return false;
        } else {
            //create a new trie
            TrieNode tempNode = _root;
            for (int i = 0; i < key.length(); i++) {
                int indexedNode = key.charAt(i) - 'a';
                // if the node is null
                if (tempNode.child[indexedNode] == null) {
                    //return false
                    return false;
                }
                //set the temp node equal to the child of indexedNode
                tempNode = tempNode.child[indexedNode];
            }

            //If word doesnt exist
            if (!tempNode.isWord) {
                //return false
                return false;
            }
                //set is word equal to false
                tempNode.isWord = false;
                //decrement size
                _size--;
                //return true
                return true;
        }
    }

    // search for a key
    // return true if an element is found; false otherwise
    public boolean find(String key) {
        // if the key is null and the length is zero
        if (key == null | key.length() == 0) {
            //return false
            return false;
            //else
        } else {
            //create a temp node
            TrieNode tempNode = _root;
            //traverse through the length and increment index
            for (int i = 0; i < key.length(); i++) {
                //set the index equal to the char at index
                int index = key.charAt(i) - 'a';
                //if the tempNode is null with the index inputted
                if (tempNode.child[index] == null) {
                    //return false
                    return false;
                } else {
                    //traverse down tree
                    tempNode = tempNode.child[index];
                }
            }
            //return false
            return tempNode.isWord;
        }
    }

    // return size of the set
    public int size() {
        return _size;
    }



}