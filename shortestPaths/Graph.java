//Brandon English
//400395427

package shortestPaths;

import java.util.ArrayList;
import java.util.Scanner;
public class Graph {
    public static final int infinity = 10000; //logical infinity
    Vertex[] v; //array of vertices
    Edge[] adj; //array storing headers of adjacency lists (adj[i] is
                //a reference to the first Edge object in the adjacency
                //list of vertex v[i])
                
    int size=0; //number of vertices

    //Constructor: constructs the undirected graph described by the input string;
    //the string contains only non-negative
    //integers separated by white spaces; the first integer is
    //the number of vertices (n); each of the following triples of integers
    //specifies an edge, namely end1, end2 and weight, where end1 and end2
    //are the indexes of the endpoints in the array of vertices
    //and weight is the weight of the edge; you may assume that the input string
    //respects the required format, that 0<=end1<=n-1, 0<=end2<=n-1,
    //and that the input represents a connected graph
    public Graph(String inputString) {
        Scanner input = new Scanner(inputString);
        size = input.nextInt(); // Read the size of the graph (number of vertices)
        v = new Vertex[size]; // Allocate the array of vertices
        // Initialize vertices and place them in the array
        adj = new Edge[size]; // Allocate the array of headers for adjacency lists
        
        // Variables to store edge information
        int end1, end2, w;
        Edge edge1;
        Vertex vrtx;
    
        while(input.hasNext()) {
            // Read next edge's information
            end1 = input.nextInt(); // First vertex of the edge
            end2 = input.nextInt(); // Second vertex of the edge
            w = input.nextInt(); // Weight of the edge
    
            // Create or retrieve the second vertex of the edge
            vrtx = v[end2] == null ? new Vertex(end2) : v[end2];
            // Create an edge and insert it at the beginning of end1's adjacency list
            edge1 = new Edge(adj[end1], vrtx, w);
            adj[end1] = edge1;
            v[end2] = vrtx; // Update the vertex array
        } // Loop ends when there are no more edges to read
    
        input.close(); // Close the scanner
    } // End of constructor
    

    public String adjListString() {
        Edge p; // Initialize an edge pointer to navigate through adjacency lists
        String s = " "; // Start with a space for formatting
        for(int i=0; i<size; i++) { // Iterate through each vertex in the graph
            p = adj[i]; // Set p to point to the first edge in the adjacency list for vertex i
            while(p != null) { // Traverse the entire adjacency list for vertex i
                // Append edge details to string s, including vertex indices and edge weight
                s += " \n edge: (v" + i +", v" + p.endPoint.index + "), weight: " + p.weight;
                p = p.next; // Move to the next edge in the list
            } // End of adjacency list traversal for vertex i
        } // End of loop through all vertices
        return s; // Return the string representation of all adjacency lists
    } // End of method
    

    public String dijkstraSP(int i, int j){
        MinBinHeap heap = new MinBinHeap(this, i);
        String sP = "";
        Edge e;
        Vertex u, topOfStack;
        int weight = 0;

        //If the starting vertex has no edges
		if (adj[v[i].index] == null)
            return null;

        while (heap.size != 0) { // Loop until all vertices are in the cloud
            u = heap.extractMin(); // Extract the vertex with the minimum key
            u.isInQ = false; // Mark the vertex as not in the queue (included in MST)
            e = adj[u.index]; // Start with the first edge in u's adjacency list
    
            while (e != null) { // Loop through all edges in u's adjacency list
                relaxEdge(u, e);
                e = e.next; // Move to the next edge in the list
            }
        }

        //Below built-in methods are purely for output
        ArrayList<Vertex> stack = new ArrayList<Vertex>();
        u = v[j];

        //TODO for all the stack business need to check for when no path exists (u.prev == null)
        while (u != v[i]) {
            stack.add(u);
            u = u.prev;
        }

        while (!stack.isEmpty()) {
            topOfStack = stack.get(stack.size() - 1);
            sP += topOfStack + ", ";
            stack.remove(stack.size() - 1);
            weight += topOfStack.key;
        }

        sP += "weight: " + String.valueOf(weight);

        return sP;
    }
    
    public String bellmanFordSP(int i, int j){
        MinBinHeap heap = new MinBinHeap(this, i);
        String sP = "";
        Edge edge;
        Vertex u, topOfStack;
        int weight = 0;

        for (int k = 0; k < adj.length; k++) {
            edge = adj[k];
            while (edge.next != null) {
                relaxEdge(v[k], edge);
            }
        }

        for (int k = 0; k < adj.length; k++) {
            edge = adj[k];
            while (edge.next != null) {
                if (v[k].key + edge.weight < edge.endPoint.key)
                    return "negative-weight cycle!";
            }
        }
        
        //Below built-in methods are purely for output
        ArrayList<Vertex> stack = new ArrayList<Vertex>();
        u = v[j];
        
        while (u != v[i]) {
            stack.add(u);
            u = u.prev;
        }

        stack.add(u);
        
        while (!stack.isEmpty()) {
            topOfStack = stack.get(stack.size() - 1);
            sP += topOfStack + ", ";
            stack.remove(stack.size() - 1);
            weight += topOfStack.key;
        }
        
        sP += "weight: " + String.valueOf(weight);

        return sP;
    }

    public String dagSP(int i, int j){
        String sP = "";
        Edge edge;
        Vertex u, topOfStack;
        int weight = 0;

        //If the starting vertex has no edges
		if (adj[v[i].index] == null)
            return null;

        v[i].key = 0;

        for (int k = i; k < adj.length - 2; k++) {
            edge = adj[k];
            while (edge.next != null) {
                relaxEdge(v[k], edge);
            }
        }

        //Below built-in methods are purely for output
        ArrayList<Vertex> stack = new ArrayList<Vertex>();
        u = v[j];

        while (u != v[i]) {
            stack.add(u);
            u = u.prev;
        }

        stack.add(u);

        while (!stack.isEmpty()) {
            topOfStack = stack.get(stack.size() - 1);
            sP += topOfStack + ", ";
            stack.remove(stack.size() - 1);
            weight += topOfStack.key;
        }

        sP += "weight: " + String.valueOf(weight);

        return sP;
    }

    Vertex[] topologicalSort(){
        Vertex []sortedVertices = new Vertex[v.length];
        int[] indegreeCount = new int[v.length];
        int in, nextIndexInSort = 0, i, adjVertexIndex;
        Edge e;
        Queue q = new Queue(this);

        for (i = 0; i < adj.length; i++) {
            e = adj[i];
            while (e != null) {
                indegreeCount[e.endPoint.index]++;
                e = e.next;
            }
        }

        for (i = 0; i < indegreeCount.length; i++) {
            in = indegreeCount[i]; 
            if (in == 0) {
                q.enqueue(i);
                v[i].isInQ = true;
            }
            else if(i == indegreeCount.length)
                return null;
        }
        

        while (!q.isEmpty()) {
            i = 0;
            nextIndexInSort = q.dequeue();
            e = adj[nextIndexInSort];

            while(e != null){
                adjVertexIndex = e.endPoint.index;
                indegreeCount[adjVertexIndex]--;
                if (!v[adjVertexIndex].isInQ && indegreeCount[adjVertexIndex] == 0) {
                    q.enqueue(adjVertexIndex);
                }
            }

            sortedVertices[i] = v[nextIndexInSort];
        }
        
    }

    public String shortestPath(int i, int j){
        int weight = 0;
        String sP = "";


        sP += "weight: " + String.valueOf(weight);
        return null;
    }


    private void relaxEdge(Vertex u, Edge e){
        if (u.key + e.weight < e.endPoint.key){
            e.endPoint.key = u.key + e.weight;
            e.endPoint.prev = u;
        }
    }

    //adjMatrix(): returns a two-dimensional array that represents
    //the adjacency matrix of the graph
    public int[][] adjMatrix(){
        // Initialize the adjacency matrix with dimensions based on the adjacency list length
        int[][] matr = new int[adj.length][adj.length]; 
        Edge adjList, adjEdge; // Declare variables to hold the adjacency list and edges
    
        // Fill the matrix with infinity values to indicate no direct connection
        for (int i = 0; i < matr.length; i++) {
            for (int j = 0; j < matr.length; j++) {
                matr[i][j] = infinity;
            }
        }
    
        // Construct the adjacency matrix by iterating over each vertex's adjacency list
        for (int i = 0; i < matr.length; i++) {
            adjList = adj[i]; // Start with the first edge in vertex i's adjacency list
    
            // Update the matrix with the weight of each edge in the adjacency list
            for(adjEdge = adjList; adjEdge != null; adjEdge = adjEdge.next)
                matr[i][adjEdge.endPoint.index] = adjEdge.weight; // Set the connection weight
        }     
    
        return matr; // Return the fully constructed adjacency matrix
    }//end method
    

}//end class