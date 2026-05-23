//Brandon English
//400395427

package shortestPaths;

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

        //create vertices
		for (int i = 0; i < size; i++)
			v[i] = new Vertex(i);
    
        while(input.hasNext()) {
            // Read next edge's information
            end1 = input.nextInt(); // First vertex of the edge
            end2 = input.nextInt(); // Second vertex of the edge
            w = input.nextInt(); // Weight of the edge
    
        
            // Create an edge and insert it at the beginning of end1's adjacency list
            edge1 = new Edge(adj[end1], v[end2], w);
            adj[end1] = edge1;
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
    
    // Time Complexity: O((V + E) log V) due to the use of a min heap (MinBinHeap) for vertex selection.
    // Space Complexity: O(V), for the heap structure in addition to the graph's storage.
    public String dijkstraSP(int i, int j){
        MinBinHeap heap = new MinBinHeap(this, i);
        String sP = "";
        Edge e;
        Vertex u;
        int weight;

        for (int k = 0; k < size; k++) {
            v[k].key = infinity;
            v[k].prev = null;
            v[k].isInQ = true;
        }

        //If the starting vertex has no edges
		if (adj[v[i].index] == null)
            return null;

        while (heap.size != 0) { // Loop until all vertices are in the cloud
            u = heap.extractMin(); // Extract the vertex with the minimum key
            u.isInQ = false; // Mark the vertex as not in the queue (included in MST)
            e = adj[u.index]; // Start with the first edge in u's adjacency list
    
            while (e != null) { // Loop through all edges in u's adjacency list
                if (e.endPoint.isInQ && u.key + e.weight < e.endPoint.key){
                    heap.decreaseKey(e.endPoint.heapIndex, u.key + e.weight);
                    e.endPoint.prev = u;
                }
                e = e.next; // Move to the next edge in the list
            }
        }

        //Output
		Vertex endVertex = v[j];
		weight = endVertex.key;

		//Prints vertices that were visited
		if (endVertex.prev == null)
            return null;

        while (endVertex != null) {
            sP = "v" + endVertex.index + ", " + sP;
            endVertex = endVertex.prev;
        }
        sP = "path: " + sP + "weight: " + weight;

		return sP;
    }
    
    // Time Complexity: O(VE), iterates through all vertices for each edge.
    // Space Complexity: O(V), no extra space needed besides the graph representation.
    public String bellmanFordSP(int i, int j){
        String sP = "";
        Vertex endVertex;
        int weight;

        for (int k = 0; k < size; k++) {
            v[k].key = infinity;
            v[k].prev = null;
            v[k].isInQ = true;
        }

        v[i].key = 0;
        Edge e;
        for (int m = 1; m <= size - 1; m++) {
            for (int n = 0; n < size; n++) {
                e = adj[n];
                while (e != null) {
                    if (v[n].key + e.weight < e.endPoint.key) {
                        e.endPoint.key = v[n].key + e.weight;
                        e.endPoint.prev = v[n];
                    }
                    e = e.next;
                }
            }
        }

        for (int m = 0; m < size; m++) {
            e = adj[m];
            while (e != null) {
                if (v[m].key + e.weight < e.endPoint.key) {
                    return "negative-weight cycle!";
                }
                e = e.next;
            }
        }
        
        
        //Output
        endVertex = v[j];
        weight = endVertex.key;

        if (endVertex.prev == null)
            return null;

        while (endVertex != null) {
            sP = "v" + endVertex.index + ", " + sP;
            endVertex = endVertex.prev;
        }

        sP = "path: " + sP + "weight: " + weight;
        return sP;
    }

    // Time Complexity: O(V+E) for topological sort plus O(V+E) for the shortest path calculation, simplifies to O(V+E).
    // Space Complexity: O(V), for the additional array to store the topological order.
    public String dagSP(int i, int j){
        Vertex[] topVerts = topologicalSort();
        int weight;
        String sP = "";

        if (topVerts == null) {
            return "Not acyclic";
        }
        
        int beginning = i;
        for (int k = 0; k < size; k++) {
            v[k].key = infinity;
            v[k].prev = null;
            v[k].isInQ = true;
            if (topVerts[k].index == i) {
                beginning = k;
            }
        }
        
        v[i].key = 0;
        Vertex nextVertex, endVertex;
        Edge edge;
        
        for (int x = beginning; x <= size - 2; x++) {
            nextVertex = topVerts[x];
            edge = adj[nextVertex.index];
            while (edge != null) {
                if (nextVertex.key + edge.weight < edge.endPoint.key) {
                    edge.endPoint.key = nextVertex.key + edge.weight;
                    edge.endPoint.prev = nextVertex;
                }
                edge = edge.next;
            }
        }

        endVertex = v[j];
        weight = endVertex.key;

        if (endVertex.prev == null)
            return null;

        while (endVertex != null) {
            sP = "v" + endVertex.index + ", " + sP;
            endVertex = endVertex.prev;
        }

        sP = "path: " + sP + "weight: " + weight;
        return sP;
    }

    // Time Complexity: O(V+E), as each vertex and edge is visited once.
    // Space Complexity: O(V), for the sortedVertices array and indegreeCount array.
    Vertex[] topologicalSort(){
        Vertex []sortedVertices = new Vertex[v.length];
        int[] indegreeCount = new int[v.length];
        int in, nextIndexInSort = 0, i, adjVertexIndex;
        Edge e;
        Queue q = new Queue(this.size);

        for (int k = 0; k < size; k++) {
            v[k].key = infinity;
            v[k].prev = null;
            v[k].isInQ = true;
        }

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
                q.enqueue(v[i]);
                v[i].isInQ = true;
            }
            else if(i == indegreeCount.length)
                return null;
        }
        

        while (!q.isEmpty()) {
            i = 0;
            nextIndexInSort = q.dequeue().index;
            e = adj[nextIndexInSort];

            while(e != null){
                adjVertexIndex = e.endPoint.index;
                indegreeCount[adjVertexIndex]--;
                if (!v[adjVertexIndex].isInQ && indegreeCount[adjVertexIndex] == 0) {
                    q.enqueue(v[adjVertexIndex]);
                }
            }

            sortedVertices[i] = v[nextIndexInSort];
        }
        return sortedVertices;
    }

    public String shortestPath(int i, int j){
        int weight = 0;
        String sP = "";


        sP += "weight: " + String.valueOf(weight);
        return null;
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