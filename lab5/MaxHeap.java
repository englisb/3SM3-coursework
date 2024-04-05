package lab5;

public class MaxHeap {
    private int[] heap; // Stores indices of items (considering 1-indexed data)
    private double[] ratios; // Value-to-weight ratios
    private int size; // Current number of elements in the heap

    public MaxHeap(int[] value, int[] weight) {
        heap = new int[value.length];
        ratios = new double[value.length];
        size = 0;

        // Start from 1 to accommodate 1-indexed arrays
        for (int i = 1; i < value.length; i++) {
            ratios[i] = (double) value[i] / weight[i];
            insert(i);
        }
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (ratios[heap[index]] > ratios[heap[parentIndex]]) {
                // Swap
                int temp = heap[index];
                heap[index] = heap[parentIndex];
                heap[parentIndex] = temp;
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void insert(int index) {
        heap[size] = index;
        heapifyUp(size);
        size++;
    }

    private void heapifyDown(int index) {
        while (index < size) {
            int leftChildIndex = 2 * index + 1;
            int rightChildIndex = 2 * index + 2;
            int largestIndex = index;

            if (leftChildIndex < size && ratios[heap[leftChildIndex]] > ratios[heap[largestIndex]]) {
                largestIndex = leftChildIndex;
            }
            if (rightChildIndex < size && ratios[heap[rightChildIndex]] > ratios[heap[largestIndex]]) {
                largestIndex = rightChildIndex;
            }

            if (largestIndex != index) {
                // Swap
                int temp = heap[index];
                heap[index] = heap[largestIndex];
                heap[largestIndex] = temp;
                index = largestIndex;
            } else {
                break;
            }
        }
    }

    public int extractMaxIndex() {
        if (size == 0) 
            return -1;
        int maxIndex = heap[1];
        heap[1] = heap[size - 1];
        size--;
        heapifyDown(1);
        return maxIndex;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
