/**
 * PriorityQueue.java
 * DCIT 308 - Mini-Lab 2
 * Custom Priority Queue (max-heap) implementation.
 * Higher priority value = processed first.
 * Uses an array-based binary heap.
 */
public class PriorityQueue {
    private Request[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 100;

    public PriorityQueue() {
        heap = new Request[DEFAULT_CAPACITY];
        size = 0;
    }

    /**
     * Insert a request with its priority.
     */
    public void insert(Request request) {
        if (size == heap.length - 1) {
            resize();
        }
        heap[++size] = request;
        swim(size); // Bubble up to maintain heap property
    }

    /**
     * Extract (remove and return) the highest-priority request.
     * @return the request with max priority, or null if empty
     */
    public Request extractMax() {
        if (isEmpty()) return null;
        Request max = heap[1];
        heap[1] = heap[size];
        heap[size] = null;
        size--;
        sink(1); // Bubble down to maintain heap property
        return max;
    }

    /**
     * Peek at the highest-priority request without removing.
     */
    public Request peek() {
        if (isEmpty()) return null;
        return heap[1];
    }

    /**
     * Check if priority queue is empty.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Get number of elements.
     */
    public int size() {
        return size;
    }

    /**
     * Swim (bubble up) — restore heap order after insertion.
     */
    private void swim(int k) {
        while (k > 1 && heap[k / 2].getPriority() < heap[k].getPriority()) {
            swap(k, k / 2);
            k = k / 2;
        }
    }

    /**
     * Sink (bubble down) — restore heap order after extraction.
     */
    private void sink(int k) {
        while (2 * k <= size) {
            int j = 2 * k;
            if (j < size && heap[j].getPriority() < heap[j + 1].getPriority()) {
                j++;
            }
            if (heap[k].getPriority() >= heap[j].getPriority()) break;
            swap(k, j);
            k = j;
        }
    }

    private void swap(int i, int j) {
        Request temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private void resize() {
        Request[] newHeap = new Request[heap.length * 2];
        for (int i = 0; i <= size; i++) {
            newHeap[i] = heap[i];
        }
        heap = newHeap;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[empty]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 1; i <= size; i++) {
            sb.append(heap[i].toShortString());
            if (i < size) sb.append(", ");
        }
        sb.append("] (max-heap)");
        return sb.toString();
    }
}

