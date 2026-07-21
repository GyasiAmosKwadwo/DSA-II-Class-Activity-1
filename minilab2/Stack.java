/**
 * Stack.java
 * DCIT 308 - Mini-Lab 2
 * Custom Stack implementation for undoing status updates.
 * Uses an array-based approach internally.
 */
public class Stack {
    private String[] elements;   // Stores action descriptions (e.g., "Updated R001: pending → resolved")
    private int top;             // Index of the top element (-1 = empty)
    private static final int DEFAULT_CAPACITY = 100;

    public Stack() {
        elements = new String[DEFAULT_CAPACITY];
        top = -1;
    }

    /**
     * Push an action onto the stack.
     */
    public void push(String action) {
        if (top == elements.length - 1) {
            resize();
        }
        elements[++top] = action;
    }

    /**
     * Pop (remove and return) the most recent action.
     * @return the action string, or null if empty
     */
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String action = elements[top];
        elements[top] = null; // Help GC
        top--;
        return action;
    }

    /**
     * Peek at the top without removing.
     */
    public String peek() {
        if (isEmpty()) return null;
        return elements[top];
    }

    /**
     * Check if stack is empty.
     */
    public boolean isEmpty() {
        return top == -1;
    }

    /**
     * Get size of stack.
     */
    public int size() {
        return top + 1;
    }

    /**
     * Double the capacity when full.
     */
    private void resize() {
        String[] newArr = new String[elements.length * 2];
        for (int i = 0; i <= top; i++) {
            newArr[i] = elements[i];
        }
        elements = newArr;
    }

    /**
     * Return all elements as an array (for trace display).
     */
    public String[] toArray() {
        String[] arr = new String[top + 1];
        for (int i = 0; i <= top; i++) {
            arr[i] = elements[i];
        }
        return arr;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[empty]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i <= top; i++) {
            sb.append(elements[i]);
            if (i < top) sb.append(" ← ");
        }
        sb.append("]");
        return sb.toString();
    }
}

