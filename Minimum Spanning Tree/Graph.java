
/** CS515 Assignment 7P Graph.java

 Name: Timothy Rybecky

 Section: 2

 Date: 11/9/2022

 Collaboration Declaration:

 Collaboration: <Drew Story>

 */
import java.util.*;
import java.util.zip.DeflaterInputStream;
//Uses DisjointSet from 7L
import set.DisjointSet;

public class Graph<T extends Comparable<T>> {

    class Edge implements Comparable<Edge> {
        public final T first;
        public final T second;
        public final int weight;

        public Edge(T v1, T v2, int w) {
            first = v1;
            second = v2;
            weight = w;
        }

        @Override
        public int compareTo(Edge rhs) {
            return Double.compare(this.weight, rhs.weight);
        }

        @Override
        public boolean equals(Object any) {
            Edge edge = (Edge) any;
            //if the first and second edges are equal return true
            if (this.first == edge.first) {
                if (this.second == edge.second) {
                    return true;
                }
            }
            //else return false
            return false;
        }

    }


    // TODO: Add data Graph data members
    T root;
    ArrayList<T> vert = new ArrayList<>();
    ArrayList<Edge> edge = new ArrayList<>();
    private final HashMap<T, LinkedList<Edge>> initialGraph = new HashMap<>();



    public T getRoot() {

        //return the root
        return root;
    }

    public Collection<T> getVertices() {
        return vert;
    }

    public Collection<Edge> getEdges() {
        return edge;
    }

    //Iterator<T> iterator() {
    //return null;
    //}

    // does nothing if vertex already in graph
    void addVertex(T v) {
        if (vert.isEmpty()) {
            root = v;
        }

        if (!vert.contains(v)) {
            initialGraph.put(v, new LinkedList<Edge>());
            vert.add(v);
        }
    }

    boolean containsVertex(T v) {
        if (vert.contains(v)) {
            boolean t = true;
            return t;
        } else {
            boolean f = false;
            return f;
        }
    }

    void addEdge(T v1, T v2, int weight) {

        //if the graph does not contain v1 add its vertex
        if (!initialGraph.containsKey(v1)) {
            addVertex(v1);
        }
        //if the graph does not contain v2 add its vertex
        if (!initialGraph.containsKey(v2)) {
            addVertex(v2);
        }
        //if th e
        initialGraph.get(v1).add(new Edge(v1, v2, weight));
        initialGraph.get(v2).add(new Edge(v2, v1, weight));
        edge.add(new Edge(v1, v2, weight));
    }

    // creates a minimum spanning tree from the graph
    // use graph = graph.generateMST(); for easy conversion
    Graph<T> generateMST() {
        //create a new pqueue
        PriorityQueue<Edge> initialPQueue = new PriorityQueue<>(this.edge);
        //create a new set
        DisjointSet<T> disSet = new DisjointSet<>();
        //craeting a new graph
        Graph<T> g = new Graph<>();
        for (T v : vert) {
            //create the set
            disSet.createSet(v);
        }
        //while the initial pqueue is empty
        while (!initialPQueue.isEmpty()) {
            //create a temp edge
            Edge temporaryEdge = initialPQueue.poll();
            //if the disjointed sets first edge is not equal to the second
            if (disSet.findSet(temporaryEdge.first) != disSet.findSet(temporaryEdge.second)) {
                //add the edges
                g.addEdge(temporaryEdge.first, temporaryEdge.second, temporaryEdge.weight);
                //add the vertex's
                g.addVertex(temporaryEdge.first);
                g.addVertex(temporaryEdge.second);
                //create a unionset of first and second

                disSet.unionSets(temporaryEdge.first, temporaryEdge.second);
            }
        }
        return g;

    }

    // returned lists, including start and target, the vertices along path
    // breadth-first traversal; best if called on MST
    List<T> findPath(T start, T target) {
        //creating the new linked list
        LinkedList<T> p = new LinkedList<>();
        //if the start is equal to the target
        if (start.equals(target)) {
            //add start to the linked list
            p.add(start);
            //return the linked list
            return p;
        }
        //parent hashmap
        HashMap<T, T> parent = new HashMap<>();
        //
        Queue<T> tempQueue = new LinkedList<>();
        tempQueue.add(start);
        parent.put(start, null);
        while (!tempQueue.isEmpty()) {
            T v = tempQueue.poll();

            for (Edge tempEdge : initialGraph.get(v)) {
                //if the parent does not contain the second tempEdge
                if (!parent.containsKey(tempEdge.second)) {
                    //put the temp edge into the parent hashmap
                    parent.put(tempEdge.second, v);
                    //add the second edge to the queue
                    tempQueue.add(tempEdge.second);
                }
            }
        }
        if (!parent.containsKey(target)) {
            return p;
        }
        T v = target;
        while (v != null) {
            p.addFirst(v);
            v = parent.get(v);
        }
        return p;
    }
}
