package lab5;

public class MaxHeap {
    private int[] heap; // Stores indices of items (considering 1-indexed data)
    private double[] ratios; // Stores the value-to-weight ratios for the items
    private int size; // Tracks the current number of elements in the heap

    /**
     * Constructor for the MaxHeap class.
     * Initializes the heap based on the value and weight of items.
     * @param value Array containing the values of the items.
     * @param weight Array containing the weights of the items.
     */
    public MaxHeap(int[] value, int[] weight) {
        // Heap and ratios arrays are initialized to match the length of the value array.
        // This assumes that value and weight arrays are of the same length.
        heap = new int[value.length];
        ratios = new double[value.length];
        size = 0; // Initially, the heap is empty.

        // Populate the heap with indices of items based on their value-to-weight ratios.
        // Iteration starts from 1 assuming a 1-indexed approach for easier heap index management.
        for (int i = 1; i < value.length; i++) {
            ratios[i] = (double) value[i] / weight[i]; // Calculate and store the ratio.
            insert(i); // Insert the index into the heap.
        }
    }

    /**
     * Adjusts the heap upwards, ensuring the max heap property is maintained after an insertion.
     * @param index The index in the heap array being adjusted upwards.
     */
    private void heapifyUp(int index) {
        // Calculate the parent's index based on the current index.
        int parentIndex = index / 2;

        // While not at the root of the heap and the current node's ratio is greater than its parent's...
        while (index > 1 && ratios[heap[index]] > ratios[heap[parentIndex]]) {
            // Swap the current node with its parent.
            int temp = heap[index];
            heap[index] = heap[parentIndex];
            heap[parentIndex] = temp;

            // Move up to the parent for the next iteration.
            index = parentIndex;
            parentIndex = index / 2;
        }
    }

    /**
     * Inserts a new item into the heap.
     * @param index The index of the item (based on the original array of values/weights) to insert.
     */
    private void insert(int index) {
        size++; // Increase the heap size.
        heap[size] = index; // Place the new index at the end of the heap.
        heapifyUp(size); // Adjust the heap upwards from the last position.
    }

    /**
     * Adjusts the heap downwards, ensuring the max heap property is maintained after an extraction.
     * @param index The index in the heap array being adjusted downwards.
     */
    private void heapifyDown(int index) {
        // Continuously adjust down as long as the index is within the bounds of the heap.
        while (index < size) {
            int leftChildIndex = 2 * index; // Calculate left child index.
            int rightChildIndex = 2 * index + 1; // Calculate right child index.
            int largestIndex = index; // Assume the current index holds the largest value.

            // Check if the left child exists and is greater than the current largest value.
            if (leftChildIndex <= size && ratios[heap[leftChildIndex]] > ratios[heap[largestIndex]]) {
                largestIndex = leftChildIndex;
            }
            // Check if the right child exists and is greater than the current largest value.
            if (rightChildIndex <= size && ratios[heap[rightChildIndex]] > ratios[heap[largestIndex]]) {
                largestIndex = rightChildIndex;
            }

            // If the largest value is not the current index, swap with the largest child.
            if (largestIndex != index) {
                int temp = heap[index];
                heap[index] = heap[largestIndex];
                heap[largestIndex] = temp;
                // Move to the largest child's index for the next iteration.
                index = largestIndex;
            } else {
                // The current node is larger than both children, so stop.
                break;
            }
        }
    }

    /**
     * Removes and returns the index of the item with the maximum value-to-weight ratio.
     * @return The index of the item with the highest ratio, or -1 if the heap is empty.
     */
    public int extractMaxIndex() {
        if (size == 0) 
            return -1; // Heap is empty.
        int maxIndex = heap[1]; // The root of the heap contains the max element.
        heap[1] = heap[size]; // Replace the root with the last element.
        size--; // Decrease the size of the heap.
        heapifyDown(1); // Adjust the heap downwards from the root.
        return maxIndex; // Return the max element's index.
    }

    /**
     * Checks if the heap is empty.
     * @return True if the heap is empty, false otherwise.
     */
    public boolean isEmpty() {
        return size == 0;
    }
}
