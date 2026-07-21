/**
 * Queue.java
 * DCIT 308 - Mini-Lab 2
 * Custom Queue implementation for normal (FIFO) request handling.
 * Uses a linked-list style internally.
 */
public class Queue {
    private Node front;   // Remove from front
    private Node rear;    // Add to rear
    private int size;

    private static class Node {
        Request data;
        Node next;
        Node(Request data) { this.data = data; }
    }

    public Queue() {
        front = rear = null;
        size = 0;
    }

    /**
     * Enqueue (add) a request to the rear.
     */
    public void enqueue(Request request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /**
     * Dequeue (remove and return) the request from the front.
     * @return the request, or null if empty
     */
    public Request dequeue() {
        if (isEmpty()) {
            return null;
        }
        Request data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    /**
     * Peek at the front without removing.
     */
    public Request peek() {
        if (isEmpty()) return null;
        return front.data;
    }

    /**
     * Check if queue is empty.
     */
    public boolean isEmpty() {
        return front == null;
    }

    /**
     * Get the number of elements.
     */
    public int size() {
        return size;
    }

    /**
     * Convert queue contents to array for trace display.
     */
    public Request[] toArray() {
        Request[] arr = new Request[size];
        Node current = front;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[empty]";
        StringBuilder sb = new StringBuilder("front→ ");
        Node current = front;
        while (current != null) {
            sb.append(current.data.toShortString());
            current = current.next;
            if (current != null) sb.append(" → ");
        }
        sb.append(" ←rear");
        return sb.toString();
    }
}

