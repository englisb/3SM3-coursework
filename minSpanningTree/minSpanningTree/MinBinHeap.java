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
        
        for (int i = 0; i < g.v.length; i++) {
            heap[i + 1] = g.v[i];
            heap[i + 1].heapIndex = i + 1;
        }
        
        Vertex key0Vertex = heap[r + 1];
        key0Vertex.heapIndex = 1;
        heap[1] = key0Vertex;
        heap[r + 1] = heap[1];          //swap vr which now has key = 0 with the first vertex in the heap (always v0)
        heap[r + 1].heapIndex = r + 1;  //and update their keys
    }//end constructor
    //NOTE: When creating the min-heap in the method minSTPrim, you need to pass
    //a reference to this Graph object; use: new MinBinHeap(this, r);
    
    //extractMin: returns the vertex with the smallest key and removes it from
    //the heap; note that every time a change is made in the heap,
    //the heapIndex of any vertex involved in the change has to be updated
    Vertex extractMin() {
        Vertex minVertex = heap[1]; // Store the minimum vertex
        heap[1] = heap[size--]; // Replace the root with the last element in the heap and decrease the size of the heap.
        heap[1].heapIndex = 1;
        
        //begin percolate down
        percolateDown(1);

        // Reset empty positions to null for clarity.
        for (int i = size + 1; i < heap.length; i++)
        heap[i] = null;
        
        return minVertex; // Return the min vertex.
    }//end method
    
    private void percolateDown(int index){        
        int smallerChildIndex;
        Vertex tempVrtx;
        
        // Continuously compare the element with its children and swap if necessary.
        while (index * 2 <= size) {
            smallerChildIndex = index * 2; // Assume the left child is the smaller.
            
            // If the right child exists and is smaller, update the index of the smaller child.
            if (index * 2 + 1 <= size && heap[index * 2 + 1].key < heap[index * 2].key) {
                smallerChildIndex = index * 2 + 1;
            }
            
            // If the element is smaller than both children, the heap is correctly ordered.
            if (heap[index].key <= heap[smallerChildIndex].key) {
                smallerChildIndex = index;
            }
            
            // Swap the vertex with the smaller child.
            tempVrtx = heap[smallerChildIndex];
            heap[smallerChildIndex] = heap[index];
            heap[smallerChildIndex].heapIndex = smallerChildIndex;
            heap[index] = tempVrtx;
            tempVrtx.heapIndex = index;
            if (index == smallerChildIndex)
                break;
            
            index = smallerChildIndex; // Move down the heap.
        }
        //percolate down end

    }
    
    //decreaseKey(int i, int newKey): decreases the key of the vertex stored
    //at index i in the heap; newKey is the new value of the key and it is
    //smaller than the old key; NOTE: after the change, the heap ordering property
    //has to be restored - use percolate up
    void decreaseKey(int i, int newKey) {
        Vertex tempVert;
        heap[i].key = newKey;

        // Adjusts the position of a newly inserted element upwards to maintain the min heap property.
        // Continuously swap the element with its parent if it's smaller than its parent.
        while(i / 2 >= 1 && heap[i].key < heap[i / 2].key){
            tempVert = heap[i / 2];
            tempVert.heapIndex = i;             //update heap index to its parent's
            heap[i / 2] = heap[i];
            heap[i / 2].heapIndex = i / 2;              //update heap index to its child's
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