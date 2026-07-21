/**
 * LinkedList.java
 * DCIT 308 - Mini-Lab 2
 * Custom Singly Linked List with an internal iterator.
 * Stores pending requests without exposing internal storage.
 */
public class LinkedList implements Iterable<Request> {
    private Node head;
    private Node tail;
    private int size;

    private static class Node {
        Request data;
        Node next;
        Node(Request data) { this.data = data; }
    }

    public LinkedList() {
        head = tail = null;
        size = 0;
    }

    /**
     * Add a request to the end of the list.
     */
    public void add(Request request) {
        Node newNode = new Node(request);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Remove a request by its request ID.
     * @return the removed request, or null if not found
     */
    public Request removeById(int requestId) {
        if (head == null) return null;

        // If head needs to be removed
        if (head.data.getRequestId() == requestId) {
            Request data = head.data;
            head = head.next;
            if (head == null) tail = null;
            size--;
            return data;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.getRequestId() == requestId) {
                Request data = current.next.data;
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;
                return data;
            }
            current = current.next;
        }
        return null; // Not found
    }

    /**
     * Get the size of the list.
     */
    public int size() {
        return size;
    }

    /**
     * Check if list is empty.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Get the head element (for peek).
     */
    public Request getFirst() {
        return (head != null) ? head.data : null;
    }

    /**
     * Returns a Java iterator for use with for-each loops.
     */
    @Override
    public java.util.Iterator<Request> iterator() {
        return new LinkedListIterator();
    }

    /**
     * Custom iterator that traverses the linked list without exposing internal nodes.
     */
    private class LinkedListIterator implements java.util.Iterator<Request> {
        private Node current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Request next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException("No more elements");
            }
            Request data = current.data;
            current = current.next;
            return data;
        }
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[empty]";
        StringBuilder sb = new StringBuilder("head→ ");
        Node current = head;
        while (current != null) {
            sb.append(current.data.toShortString());
            current = current.next;
            if (current != null) sb.append(" → ");
        }
        sb.append(" →null");
        return sb.toString();
    }
}

