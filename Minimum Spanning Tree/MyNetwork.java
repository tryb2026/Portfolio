/** CS515 Assignment 7P MyNetwork.java

 Name: Timothy Rybecky

 Section: 2

 Date: 11/9/2022

 Collaboration Declaration:

 Collaboration: <Drew Story>

 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;
import java.util.Arrays;

public class MyNetwork {

    private Graph<String> g;
    private Graph<String> mst;
    LinkedList<String> sshStack = new LinkedList<>();

    public String currentNode() {
        return sshStack.peek();
    }

    public void readGraph(BufferedReader file) {
        //creating a new graph
        g = new Graph<>();
        try {
            //if the file is not null add the edges and parse the weights and check the character positions
            if (file != null) {
                String str = file.readLine();
                while (str != null) {
                    if (str.length() > 0) {
                        String[] p = str.split(" ");
                        String f = p[0].charAt(0) + "";
                        String t = p[1].charAt(0) + "";
                        int w = Integer.parseInt(p[2]);
                        g.addEdge(f, t, w);
                    }
                    str = file.readLine();
                }
                sshStack.push(g.getRoot());
            }
            } catch (IOException e) {
                System.out.println("error reading graph from file.");
            }
            mst = g.generateMST();
        }

    public Graph<String> getFullNetwork() {
        //return the network g
        return g;
    }

    public Graph<String> getMST() {
        //returning the minimal spanning tree
        return mst;
    }


    public String ping(String target) {
        //create the string builder
        StringBuilder sb = new StringBuilder();
        //if the mst vertex contains the target
        if (mst.vert.contains(target)) {
            //create a new list to find the path of the mst
            List<String> path = mst.findPath(currentNode(), target);
            sb.append("From: ");
            //if the size is greater than one get the current path
            if (path.size() > 1) {
                sb.append(path.get(0));
                //increment thorough if the path size is less than the current size
                for (int index = 1; index < path.size(); index++) {
                    //print the path
                    sb.append("\n").append("  To: ").append(path.get(index));

                }
            } else {
                sb.append(path.get(0)).append("\n").append("  To: ").append(path.get(0));
            }
        } else {
            sb.append("Cannot find node. Available nodes are:");

            for (String str : mst.vert) {
                sb.append("\n").append("   To: " + str);
            }
        }
        return sb.toString();
    }

    public void ssh(String target) {
        //create a new string builder
        StringBuilder sb = new StringBuilder();
        //if the mst vert contains target check for the nodes

        if (mst.vert.contains(target)) {

            sshStack.push(target);

        } else {
            sb.append("Cannot find node. Available nodes are:");

            for (String str : mst.vert) {
                sb.append("\n").append("    " + str);
            }

            System.out.println(sb);
        }
    }

    public void exit() {
        //if hte stack is empty
        if (sshStack.isEmpty()) {
            //exit
            System.exit(0);
        } else {
            //else pop
            sshStack.pop();
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("usage: java MyNetwork <filename>");
            return;
        }

        BufferedReader file;
        try {
            Path filePath = Paths.get("src", "main", "input_files", args[0]);
            file = new BufferedReader(new FileReader(filePath.toFile()));
        } catch (IOException e) {
            System.out.println("error opening " + args[0] + " for input.");
            return;
        }

        MyNetwork n = new MyNetwork();
        n.readGraph(file);

        String commandLine, currentNode, target;
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        while ((currentNode = n.currentNode()) != null) {
            System.out.println("<" + currentNode + ">#");

            try {
                commandLine = in.readLine();
            } catch (IOException e) {
                System.out.println("Error reading command");
                e.printStackTrace();
                continue;
            }

            String[] p = commandLine.split(" ");
            String command = p[0];
            switch (command) {
                case "ping" -> {
                    target = p[1];
                    System.out.println(n.ping(target));
                }
                case "ssh" -> {
                    target = p[1];
                    n.ssh(target);
                }
                case "exit" -> n.exit();
                default -> System.out.println("unknown command: " + command);
            }
        }
    }
}
