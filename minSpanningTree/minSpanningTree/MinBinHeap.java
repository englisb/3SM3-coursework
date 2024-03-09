package minSpanningTree;

public class MinBinHeap {
    Vertex[] heap;
    int size = 0;
    //Constructor: allocates the heap array, sets the key of v[r] to 0 and
    //places v[r] at the root; sets the keys of the remaining vertices
    //to logical infinity and copies them in the heap;
    //initializes heapIndex for each vertex appropriately
    public MinBinHeap(Graph g, int r) {
        size = g.v.length;
        heap = new Vertex[size + 1];
        g.v[r].key = 0;
        heap[1] = g.v[r];

        for (int i = 0; i < g.v.length; i++) {
            heap[i + 1] = g.v[i];
            heap[i + 1].heapIndex = i;
        }

        
    }//end constructor
    //NOTE: When creating the min-heap in the method minSTPrim, you need to pass
    //a reference to this Graph object; use: new MinBinHeap(this, r);
    
    //extractMin: returns the vertex with the smallest key and removes it from
    //the heap; note that every time a change is made in the heap,
    //the heapIndex of any vertex involved in the change has to be updated
    Vertex extractMin() {
        Vertex minVertex = heap[1]; // Store the minimum vertex
        heap[1] = heap[size--]; // Replace the root with the last element in the heap and decrease the size of the heap.
        
        //begin percolate down
        //TODO make sure heapIndex updates correctly for all vertices        
        int index = 1, smallerChildIndex;
        Vertex tempVrtx;
        
        // Continuously compare the element with its children and swap if necessary.
        while (index * 2 <= size) {
            smallerChildIndex = index * 2; // Assume the left child is the smaller.
            
            // If the right child exists and is smaller, update the index of the smaller child.
            if (index * 2 + 1 <= size && heap[index * 2 + 1].key < heap[index * 2].key) {
                smallerChildIndex = index * 2 + 1;
            }
            
            // If the element is smaller than both children, the heap is correctly ordered.
            if (minVertex.key <= heap[smallerChildIndex].key) {
                break;
            }
            
            // Swap the vertex with the smaller child.
            tempVrtx = heap[smallerChildIndex];
            heap[smallerChildIndex] = minVertex;
            minVertex.heapIndex = smallerChildIndex;
            heap[index] = tempVrtx;
            tempVrtx.heapIndex = index;
            index = smallerChildIndex; // Move down the heap.
        }
        //percolate down end

        // Reset empty positions to null for clarity.
        for (int i = size + 1; i < heap.length; i++)
            heap[i] = null;
    
        minVertex.isInQ = false;
        
        return minVertex; // Return the min vertex.
    }//end method
    
    //decreaseKey(int i, int newKey): decreases the key of the vertex stored
    //at index i in the heap; newKey is the new value of the key and it is
    //smaller than the old key; NOTE: after the change, the heap ordering property
    //has to be restored - use percolate up
    void decreaseKey(int i, int newKey) {
        Vertex u = heap[i], tempVert;
        u.key = newKey;

        i = u.heapIndex;
        // Adjusts the position of a newly inserted element upwards to maintain the min heap property.
        // Continuously swap the element with its parent if it's smaller than its parent.
        //TODO have to update .prev here
        while(i / 2 >= 1 && heap[i].key < heap[i / 2].key){
            tempVert = heap[i / 2];
            tempVert.heapIndex = i / 2;             //update heap index to its parent's
            heap[i / 2] = heap[i];
            heap[i / 2].heapIndex = i;              //update heap index to its child's
            heap[i] = tempVert;
            i /= 2;                              //move up the heap
        }

    }//end method

    public String toString(){
        String s = "\n The heap size is " + size + "\n The items’ labels are: \n";
        for(int i=1; i < size+1; i++) {
            s += heap[i].index + " key: ";
            s += heap[i].key + "\n";
        } //end for
        return s;
    }//end method
}//end class