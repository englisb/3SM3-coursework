//Brandon English
//400395427

package shortestPaths;

public class MinBinHeap {
    // Initialize the heap array and size
    Vertex[] heap;
    int size = 0;

    public MinBinHeap(Graph g, int r) {
        // Select the root vertex based on given index r and set its key to 0
        Vertex key0Vertex = g.v[r];
        size = 1;
        heap = new Vertex[g.size + 1]; // Allocate the heap array with one extra space for ease of indexing (1-based)
        key0Vertex.key = 0; // Set the key of the root vertex to 0

        heap[1] = key0Vertex;
        key0Vertex.heapIndex = 1;

        // Initialize the heap with graph vertices and set their initial heapIndex
        for (int i = 0; i < g.size; i++) {
			if (i != r) {
				size++;
				heap[size] = g.v[i];
				g.v[i].heapIndex = size;
			}
		}

        // // Place the root vertex at the start of the heap and adjust heapIndex accordingly
        // key0Vertex.heapIndex = 1; // Ensure the root vertex has heapIndex 1
        // heap[r + 1] = heap[1]; // Swap the root vertex with the first vertex in the heap
        // heap[1] = key0Vertex; // Place the root vertex at the beginning of the heap
        // heap[r + 1].heapIndex = r + 1; // Update the heapIndex of the swapped vertex
    }//end constructor

    
    
    //extractMin: returns the vertex with the smallest key and removes it from
    //the heap; note that every time a change is made in the heap,
    //the heapIndex of any vertex involved in the change has to be updated
    Vertex extractMin() {
        Vertex minVertex = heap[1]; // Store the minimum vertex (root of the heap)
        heap[1] = heap[size--]; // Replace the root with the last element and decrease heap size
        heap[1].heapIndex = 1; // Reset the heapIndex of the new root to 1
    
        percolateDown(1); // Restore the heap order by percolating the new root down
    
        return minVertex; // Return the minimum vertex extracted from the heap
    }//end method
    
    
    private void percolateDown(int index) {        
        while (index * 2 <= size) {
            int leftChildIdx = index * 2;
            int rightChildIdx = index * 2 + 1;
            int smallerChildIndex = leftChildIdx;
    
            if (rightChildIdx <= size && heap[rightChildIdx].key < heap[leftChildIdx].key) {
                smallerChildIndex = rightChildIdx;
            }
            
            if (heap[index].key <= heap[smallerChildIndex].key) {
                break; // The current node is in the correct position; no swap needed.
            }
            
            // Swap the current node with its smaller child.
            Vertex temp = heap[smallerChildIndex];
            heap[smallerChildIndex] = heap[index];
            heap[index] = temp;
            
            // Update heapIndex for both nodes involved in the swap.
            heap[smallerChildIndex].heapIndex = smallerChildIndex;
            heap[index].heapIndex = index;
            
            index = smallerChildIndex; // Move down to the smaller child's position.
        }
    }
      
    
    //decreaseKey(int i, int newKey): decreases the key of the vertex stored
    //at index i in the heap; newKey is the new value of the key and it is
    //smaller than the old key; NOTE: after the change, the heap ordering property
    //has to be restored - use percolate up
    void decreaseKey(int i, int newKey) {
        heap[i].key = newKey; // Update the key of the vertex at index i to newKey
        percolateUp(i);
    }//end method
    
    private void percolateUp(int i) {
        Vertex tempVert; // Temporary vertex
        // Continuously compare the element with its parent and swap if necessary.
        while (i / 2 >= 1 && heap[i].key < heap[i / 2].key) {
            tempVert = heap[i / 2];
            tempVert.heapIndex = i;
            heap[i / 2] = heap[i];
            heap[i / 2].heapIndex = i / 2;
            heap[i] = tempVert;
            i = i / 2;
        }
    }

    public String toString(){
        String s = "\n The heap size is " + size + "\n The items’ labels are: \n";
        for(int i=1; i < size+1; i++) {
            s += heap[i].index + " key: ";
            s += heap[i].key + "\n";
        } //end for
        return s;
    }//end method
}//end class