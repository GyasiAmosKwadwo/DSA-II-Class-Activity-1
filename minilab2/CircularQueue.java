/**
 * CircularQueue.java
 * DCIT 308 - Mini-Lab 2
 * Fixed-size Circular Queue implementation simulating a waiting area with wrap-around.
 * When full, new requests are rejected (edge case).
 */
public class CircularQueue {
    private Request[] buffer;
    private int front;      // Index of front element
    private int rear;       // Index where next element will be inserted
    private int size;       // Current number of elements
    private int capacity;   // Maximum capacity

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        this.buffer = new Request[capacity];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    /**
     * Enqueue a request into the circular queue.
     * @return true if successful, false if queue is full
     */
    public boolean enqueue(Request request) {
        if (isFull()) {
            return false; // Edge case: queue full
        }
        buffer[rear] = request;
        rear = (rear + 1) % capacity; // Wrap-around
        size++;
        return true;
    }

    /**
     * Dequeue (remove) a request from the front.
     * @return the request, or null if empty
     */
    public Request dequeue() {
        if (isEmpty()) {
            return null; // Edge case: queue empty
        }
        Request data = buffer[front];
        buffer[front] = null;
        front = (front + 1) % capacity; // Wrap-around
        size--;
        return data;
    }

    /**
     * Check if the circular queue is empty.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Check if the circular queue is full.
     */
    public boolean isFull() {
        return size == capacity;
    }

    /**
     * Get current number of elements.
     */
    public int size() {
        return size;
    }

    /**
     * Get capacity.
     */
    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[empty]";
        StringBuilder sb = new StringBuilder("front→ ");
        int count = 0;
        int idx = front;
        while (count < size) {
            sb.append(buffer[idx].toShortString());
            idx = (idx + 1) % capacity;
            count++;
            if (count < size) sb.append(" → ");
        }
        sb.append(" ←rear  (capacity=" + capacity + ")");
        return sb.toString();
    }
}

