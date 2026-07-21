/**
 * Deque.java
 * DCIT 308 - Mini-Lab 2
 * Custom Deque (Double-Ended Queue) implementation.
 * Allows insertion and removal at both ends.
 */
public class Deque {
    private Node front;
    private Node rear;
    private int size;

    private static class Node {
        Request data;
        Node prev;
        Node next;
        Node(Request data) { this.data = data; }
    }

    public Deque() {
        front = rear = null;
        size = 0;
    }

    /**
     * Add a request to the front of the deque.
     */
    public void addFront(Request request) {
        Node newNode = new Node(request);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            newNode.next = front;
            front.prev = newNode;
            front = newNode;
        }
        size++;
    }

    /**
     * Add a request to the rear of the deque.
     */
    public void addRear(Request request) {
        Node newNode = new Node(request);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            newNode.prev = rear;
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /**
     * Remove and return the request from the front.
     */
    public Request removeFront() {
        if (isEmpty()) return null;
        Request data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        } else {
            front.prev = null;
        }
        size--;
        return data;
    }

    /**
     * Remove and return the request from the rear.
     */
    public Request removeRear() {
        if (isEmpty()) return null;
        Request data = rear.data;
        rear = rear.prev;
        if (rear == null) {
            front = null;
        } else {
            rear.next = null;
        }
        size--;
        return data;
    }

    /**
     * Peek at the front element.
     */
    public Request peekFront() {
        return (front != null) ? front.data : null;
    }

    /**
     * Peek at the rear element.
     */
    public Request peekRear() {
        return (rear != null) ? rear.data : null;
    }

    /**
     * Check if deque is empty.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Get size of deque.
     */
    public int size() {
        return size;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[empty]";
        StringBuilder sb = new StringBuilder("front→ ");
        Node current = front;
        while (current != null) {
            sb.append(current.data.toShortString());
            current = current.next;
            if (current != null) sb.append(" ↔ ");
        }
        sb.append(" ←rear");
        return sb.toString();
    }
}

