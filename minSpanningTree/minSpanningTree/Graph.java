//Brandon English
//400395427

package minSpanningTree;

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
        Edge edge1, edge2;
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
    
            // Repeat the process for the opposite direction to maintain the undirected nature
            vrtx = v[end1] == null ? new Vertex(end1) : v[end1];
            edge2 = new Edge(adj[end2], vrtx, w);
            adj[end2] = edge2;
            v[end1] = vrtx; // Update the vertex array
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
    

    //minSTPrim(int r): finds a minimum spanning tree using Prim’s algorithm
    //implemented with a min-heap, starting at vertex v[r];
    //returns a string that lists all edges in the MST,
    //in the order they were found; see the output of the test class
    //for clarification on the format of the string;
    //you may assume that r is a valid index in the vertex array
    //and that the graph is connected
    public String minSTPrim (int r) {
        MinBinHeap heap = new MinBinHeap(this, r); // Initialize the heap with the graph and root vertex r
        String MST = "MST: "; // Start building the MST string representation
        Edge e;
        Vertex u;
    
        v[r].key = 0; // Set the key of the starting vertex to 0
      
        while (heap.size != 0) { // Loop until all vertices are included in the MST
            u = heap.extractMin(); // Extract the vertex with the minimum key
            u.isInQ = false; // Mark the vertex as not in the queue (included in MST)
            e = adj[u.index]; // Start with the first edge in u's adjacency list
    
            while (e != null) { // Loop through all edges in u's adjacency list
                if(e.endPoint.isInQ && e.weight < e.endPoint.key){
                    e.endPoint.prev = u; // Update the predecessor of the adjacent vertex
                    heap.decreaseKey(e.endPoint.heapIndex, e.weight); // Decrease the key to the edge weight
                }
                e = e.next; // Move to the next edge in the list
            }
    
            if (u.prev != null) // If u is not the starting vertex, add it to the MST string
                MST += "(v" + u.index + " , v" + u.prev.index + "), ";
        }
    
        return MST; // Return the MST string representation
    }//end method
    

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