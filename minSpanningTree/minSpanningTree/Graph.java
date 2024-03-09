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
        size = input.nextInt();
        v = new Vertex[size]; //alllocate the array of vertices
        //create the Vertex objects and place them in the array
        adj = new Edge[size]; //alllocate the array of headers to adjacency lists
        //read the info from the string
        int end1;
        int end2; 
        int w;
        Edge edge1, edge2;
        Vertex vrtx;
        while(input.hasNext()){
            //read next edge
            end1 = input.nextInt();
            end2 = input.nextInt();
            w = input.nextInt();

            //create an edge with endPoint=end2
            vrtx = new Vertex(end2);
            edge1 = new Edge(adj[end1], vrtx, w);
            
            //insert it in the adjacency list of end1
            adj[end1] = edge1;
            v[end2] = vrtx;

            //create an edge with endPoint=end1 and
            vrtx = new Vertex(end1);
            edge2 = new Edge(adj[end2], vrtx, w);
            
            //insert it in the adjacency list of end2
            adj[end2] = edge2;
            v[end1] = vrtx;

            //each insertion is made at the beginning of the list
        }//end while
    }//end constructor

    public String adjListString() {
        Edge p; //edge pointer
        String s = " ";
        for(int i=0; i<size; i++) {
            p = adj[i]; //p points to first edge in the adjacency list of v[i]
            //scan adjacency list of v[i]
            while(p != null) {
                s += " \n edge: (v" + i +", v" + p.endPoint.index + "), weight: "
                + p.weight;
                p = p.next; //move to next edge in the current list
            }//end while
        }// end for
        return s;
    } // end method

    //minSTPrim(int r): finds a minimum spanning tree using Prim’s algorithm
    //implemented with a min-heap, starting at vertex v[r];
    //returns a string that lists all edges in the MST,
    //in the order they were found; see the output of the test class
    //for clarification on the format of the string;
    //you may assume that r is a valid index in the vertex array
    //and that the graph is connected
    public String minSTPrim (int r) {
        MinBinHeap heap = new MinBinHeap(this, r);
        String MST = "";
        Edge e;
        //original stuff from heap class prior to my understanding starts here

        Vertex u = v[r];         //u is the vertex currently being inspected, v will be the adjacent vertices
        u.key = 0;                                      //to u that will be examined

        int i = 0;                                                  //vertex counter
        while (heap.size != 0) {                         //looping through all vertices to make the MST
            e = adj[u.index];                 //store the first edge of u for inspection
            while (e != null) {             //if the edge is null, no more vertices left in u's adjacency list
                if(e.endPoint.isInQ == true && e.endPoint.key < e.weight)
                    heap.decreaseKey(e.endPoint.heapIndex, e.weight);
                e = e.next;                         //store the next edge in u's adjacency list for inspection
            }
            u = heap.extractMin();
            MST += String.valueOf(u.prev.index) + "-->" + String.valueOf(u.index);
            i++;
        }


        return MST;
    }//end method

    //adjMatrix(): returns a two-dimensional array that represents
    //the adjacency matrix of the graph
    public int[][] adjMatrix(){
        int[][] matr = new int[adj.length][];
        Edge adjList, adjEdge;
        int j;

        for (int i = 0; i < matr.length; i++) {
            adjList = adj[i];
            adjEdge = adjList;
            for(j = 0; adjEdge != null; j++, adjEdge = adjEdge.next) ;

            matr[i] = new int[j];
            adjEdge = adjList;

            for(j = 0; adjEdge != null; j++, adjEdge = adjEdge.next)
                matr[i][j] = adjEdge.endPoint.index;

            adjList = adjList.next;
        }
                    //e1-->e2-->e3-->e4-->e5-->e6        

        return matr;
    }//end method

}//end class