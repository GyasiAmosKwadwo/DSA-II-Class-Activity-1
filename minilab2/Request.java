/**
 * Request.java
 * DCIT 308 - Mini-Lab 2
 * Represents a student service request with ID, student name, description, priority, timestamp, and status.
 */
public class Request {
    private int requestId;
    private String studentName;
    private String description;
    private int priority;       // Higher number = higher priority (for priority queue)
    private String timestamp;   // When the request was submitted
    private String status;      // e.g., "pending", "in-progress", "resolved"

    // Constructor
    public Request(int requestId, String studentName, String description, int priority, String timestamp) {
        this.requestId = requestId;
        this.studentName = studentName;
        this.description = description;
        this.priority = priority;
        this.timestamp = timestamp;
        this.status = "pending";
    }

    // Getters & Setters
    public int getRequestId() { return requestId; }
    public String getStudentName() { return studentName; }
    public String getDescription() { return description; }
    public int getPriority() { return priority; }
    public String getTimestamp() { return timestamp; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("R%03d | %-15s | %-20s | Priority: %d | %s",
                requestId, studentName, description, priority, status);
    }

    // Short display for trace tables
    public String toShortString() {
        return String.format("R%03d(p=%d,%s)", requestId, priority, status);
    }
}

