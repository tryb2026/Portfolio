
/** CS515 Lab 7L

File: ConnectChecker.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 3/23/23

Collaboration Declaration:

Lab Partner:<none>

Collaboration: <none>

*/

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.Queue;
import java.util.Vector;
import java.util.List;

public class ConnectChecker {

    public StringBuilder printPath(List<Character> l, StringBuilder result) { // print in reverse order
        StringBuilder res = new StringBuilder();

        // TO IMPLEMENT

        ListIterator<Character> c = l.listIterator(l.size());
        while (c.hasPrevious()) {
            res.append(c.previous());
            res.append(' ');

        }
        result.append(res.toString().trim());
        result.append(" \n");
        return result;
    }

    public String checkHelper(Map<Character, List<Character>> g, char start, char endOfQueue) {
        StringBuilder str = new StringBuilder();
        List<Character> tempPath = new LinkedList<>();
        Map<Character, Character> parent = new HashMap<>();
        Queue<Character> queue = new LinkedList<>();
        Set<Character> set = new HashSet<>();
        parent.put(start, null);
        queue.add(start);
        while (!queue.isEmpty()) {
            char polledQueue = queue.poll();
            if (polledQueue == endOfQueue) {
                str.append("path found.\n");
                tempPath.add(endOfQueue);
                while (parent.get(polledQueue) != null) {
                    tempPath.add(parent.get(polledQueue));
                    polledQueue = parent.get(polledQueue);
                }
                printPath(tempPath, str);
                return str.toString();
            }

            if (g.containsKey(polledQueue)) {
                for (char ch : g.get(polledQueue)) {
                    if (set.contains(ch)) {
                        queue.add(ch);
                        set.add(ch);
                        parent.put(ch, polledQueue);
                    }
                }
            }

        }
        str.append("Path not found!\n");
        return str.toString();
    }

    public String check(BufferedReader is) throws IOException {
        // build the graph
        Map<Character, List<Character>> graph = new HashMap<Character, List<Character>>();
        char v1, v2, start, end;
        String line;
        StringBuilder str = new StringBuilder();
        LinkedList<Character> path = new LinkedList<>();
        while ((line = is.readLine()) != null) {
            if (line.length() < 1)
                continue;
            String[] tokens = line.split(" ");

            // REPLACE WITH CODE TO STORE EDGE IN GRAPH
            v1 = tokens[0].charAt(0);
            v2 = tokens[1].charAt(0);
            path.add(v2);
            if (v1 != '?') {
                if (graph.containsKey(v1)) {
                    graph.get(v1).add(v2);
                } else {
                    graph.put(v1, path);
                }
            } else {
                start = tokens[1].charAt(0);
                end = tokens[2].charAt(0);
                str.append("From " + start + " to " + end + " : ");
                str.append(checkHelper(graph, start, end));

            }
        }

        // display stored graph

        // PROCESS QUERIES

        return str.toString();

    }

}
