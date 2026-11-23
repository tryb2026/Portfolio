
/** CS515 Project 5P 

File: HuffTree.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 3/9/2023

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <none>

*/
import java.util.Objects;

import PQueue.PQueue;

public class HuffTree {
    HuffNode _root;

    public void buildTree(char[] chs, int[] freqs, int size) {
        // TO IMPLEMENT

        PQueue<HuffNode> p = new PQueue<>(HuffNode.class, size);
        // check if the build is less than the size of the queue

        for (int checkForBuiltTree = 0; checkForBuiltTree < size; checkForBuiltTree++) {
            HuffNode createdTree = new HuffNode(null, null, freqs[checkForBuiltTree], chs[checkForBuiltTree]);
            p.insert(createdTree);
        }
        while (p.size() > 1) {
            HuffNode first = p.findMin();
            p.deleteMin();
            HuffNode second = p.findMin();
            p.deleteMin();
            HuffNode total = new HuffNode(first, second, first.freq + second.freq, (char) (first.data - second.data));
            _root = total;
            p.insert(total);
        }
    }

    public String getCode(char ch) {
        // TO IMPLEMENT
        String temp = "";
        return createCode(this._root, ch, temp);
    }

    private String createCode(HuffNode root, char currentChar, String str) {
        String temp = "";
        String position1 = "0";
        String positionTwo = "1";
        String positionThree = "-1";
        HuffNode nullNode = null;
        while (root == nullNode) {
            return temp;
        }
        if (root.data == currentChar) {
            return str;
        }
        String leftNode = createCode(root.left, currentChar, str + position1);
        String rightNode = createCode(root.right, currentChar, str + positionTwo);
        while (!Objects.equals(leftNode, temp)) {
            return leftNode;
        }
        if (!Objects.equals(rightNode, temp)) {
            return rightNode;

        } else {
            return temp;
        }

    }

    private class HuffNode implements Comparable<HuffNode> {
        HuffNode left;
        HuffNode right;
        int freq;
        char data;
        String code;

        public HuffNode(HuffNode left, HuffNode right, int freq, char data) {
            this.left = left;
            this.right = right;
            this.freq = freq;
            this.data = data;
        }

        @Override
        public int compareTo(HuffNode o) {
            // TO IMPLEMENT
            return this.freq - o.freq;
        }
    }
}