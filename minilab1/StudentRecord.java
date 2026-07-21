/**
 * StudentRecord.java
 * DCIT 308 - Mini-Lab 1
 * Represents a student record with indexNumber, name, programme, score, and submissionTime.
 */
public class StudentRecord {
    private int indexNumber;      // Unique student ID (used for sorting in Merge Sort)
    private String name;          // Student name
    private String programme;     // Programme of study
    private int score;            // Quiz score (used for Selection Sort & Insertion Sort)
    private String submissionTime; // Submission timestamp

    // Constructor
    public StudentRecord(int indexNumber, String name, String programme, int score, String submissionTime) {
        this.indexNumber = indexNumber;
        this.name = name;
        this.programme = programme;
        this.score = score;
        this.submissionTime = submissionTime;
    }

    // Getters
    public int getIndexNumber() { return indexNumber; }
    public String getName() { return name; }
    public String getProgramme() { return programme; }
    public int getScore() { return score; }
    public String getSubmissionTime() { return submissionTime; }

    // Display record as a string
    public String toString() {
        return String.format("| %-8d | %-20s | %-10s | %-5d | %-12s |",
                indexNumber, name, programme, score, submissionTime);
    }

    // Static method to print table header
    public static String getTableHeader() {
        return "+----------+----------------------+------------+-------+--------------+\n" +
               "| IndexNo  | Name                 | Programme  | Score | SubmitTime   |\n" +
               "+----------+----------------------+------------+-------+--------------+";
    }

    public static String getTableFooter() {
        return "+----------+----------------------+------------+-------+--------------+";
    }
}

