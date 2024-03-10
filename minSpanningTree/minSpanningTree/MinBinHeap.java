//Brandon English
//400395427

package minSpanningTree;

public class MinBinHeap {
    // Initialize the heap array and size
    Vertex[] heap;
    int size = 0;

    public MinBinHeap(Graph g, int r) {
        // Select the root vertex based on given index r and set its key to 0
        Vertex key0Vertex = g.v[r];
        size = g.v.length; // Set heap size to match the number of vertices in the graph
        heap = new Vertex[size + 1]; // Allocate the heap array with one extra space for ease of indexing (1-based)
        g.v[r].key = 0; // Set the key of the root vertex to 0

        // Initialize the heap with graph vertices and set their initial heapIndex
        for (int i = 0; i < g.v.length; i++) {
            heap[i + 1] = g.v[i]; // Copy vertices into heap, starting at index 1 for 1-based indexing
            heap[i + 1].heapIndex = i + 1; // Set heapIndex for each vertex to match its position in the heap
        }

        // Place the root vertex at the start of the heap and adjust heapIndex accordingly
        key0Vertex.heapIndex = 1; // Ensure the root vertex has heapIndex 1
        heap[r + 1] = heap[1]; // Swap the root vertex with the first vertex in the heap
        heap[1] = key0Vertex; // Place the root vertex at the beginning of the heap
        heap[r + 1].heapIndex = r + 1; // Update the heapIndex of the swapped vertex
    }//end constructor

    
    
    //extractMin: returns the vertex with the smallest key and removes it from
    //the heap; note that every time a change is made in the heap,
    //the heapIndex of any vertex involved in the change has to be updated
    Vertex extractMin() {
        Vertex minVertex = heap[1]; // Store the minimum vertex (root of the heap)
        heap[1] = heap[size--]; // Replace the root with the last element and decrease heap size
        heap[1].heapIndex = 1; // Reset the heapIndex of the new root to 1
    
        percolateDown(1); // Restore the heap order by percolating the new root down
    
        // Clear out any stale references beyond the current heap size for garbage collection
        for (int i = size + 1; i < heap.length; i++)
            heap[i] = null;
    
        return minVertex; // Return the minimum vertex extracted from the heap
    }//end method
    
    
    private void percolateDown(int index) {        
        int smallerChildIndex;
        Vertex tempVrtx;
        
        // Continuously compare the element with its children and swap if necessary
        while (index * 2 <= size) {
            smallerChildIndex = index * 2; // Assume the left child is the smaller
    
            // If the right child exists and is smaller, update the index of the smaller child
            if (index * 2 + 1 <= size && heap[index * 2 + 1].key < heap[index * 2].key) {
                smallerChildIndex = index * 2 + 1;
            }
            
            // If the parent vertex is smaller or equal to its smallest child, it's in the right position
            if (heap[index].key <= heap[smallerChildIndex].key) {
                break; // The heap is correctly ordered, exit the loop
            }
            
            // Swap the vertex with the smaller child to maintain heap property
            tempVrtx = heap[smallerChildIndex];
            heap[smallerChildIndex] = heap[index];
            heap[index] = tempVrtx;
            
            // Update heapIndex for swapped vertices
            heap[smallerChildIndex].heapIndex = smallerChildIndex;
            heap[index].heapIndex = index;
            
            index = smallerChildIndex; // Move down to the next level of the heap
        }
    }    
    
    //decreaseKey(int i, int newKey): decreases the key of the vertex stored
    //at index i in the heap; newKey is the new value of the key and it is
    //smaller than the old key; NOTE: after the change, the heap ordering property
    //has to be restored - use percolate up
    void decreaseKey(int i, int newKey) {
        Vertex tempVert;
        heap[i].key = newKey; // Update the key of the vertex at index i to newKey
    
        // Adjusts the position of the vertex upwards to maintain the min heap property
        while(i / 2 >= 1 && heap[i].key < heap[i / 2].key) {
            // Swap the vertex with its parent if it's smaller than its parent
            tempVert = heap[i / 2];
            heap[i / 2] = heap[i];
            heap[i] = tempVert;
    
            // Update heapIndex for both vertices involved in the swap
            heap[i].heapIndex = i; // The child's new index is the parent's old index
            heap[i / 2].heapIndex = i / 2; // The parent's new index is its original position / 2
    
            i /= 2; // Move up to the parent's position for next iteration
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