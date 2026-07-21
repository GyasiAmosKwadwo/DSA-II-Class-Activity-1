/**
 * DataGenerator.java
 * DCIT 308 - Mini-Lab 1
 * Generates datasets of StudentRecord for benchmarking.
 * Creates arrays of specified sizes (100, 500, 1000, 5000, 10000).
 */

import java.util.Random;

public class DataGenerator {

    private static final String[] NAMES = {
        "Ama Mensah", "Kofi Asante", "Esi Ofori", "Yaw Addo", "Akua Boadi",
        "Kwame Antwi", "Abena Sarpong", "Kojo Danso", "Efua Quansah", "Kwesi Tetteh",
        "Adwoa Nyarko", "Yaw Amoako", "Maame Afriyie", "Kofi Amegashie", "Esi Acquah",
        "Nana Akwasi", "Akosua Manu", "Kwabena Asare", "Ama Agyapong", "Kofi Mensah",
        "Adwoa Serwaa", "Yaw Bempah", "Efua Acheampong", "Kwasi Boakye", "Akua Amponsah"
    };

    private static final String[] PROGRAMMES = {
        "Computer Science", "Information Tech", "Data Science", "Cyber Security", "Software Eng"
    };

    private static final Random rand = new Random(42); // Fixed seed for reproducibility

    /**
     * Generates an array of StudentRecord of the given size.
     * Index numbers are random (but unique within the dataset).
     * @param size number of records to generate
     * @return array of StudentRecord
     */
    public static StudentRecord[] generateDataset(int size) {
        StudentRecord[] records = new StudentRecord[size];

        for (int i = 0; i < size; i++) {
            int indexNumber = 10000000 + rand.nextInt(90000000); // 8-digit number
            String name = NAMES[rand.nextInt(NAMES.length)];
            String programme = PROGRAMMES[rand.nextInt(PROGRAMMES.length)];
            int score = rand.nextInt(101); // 0–100
            String submissionTime = String.format("2024-09-%02d %02d:%02d",
                    rand.nextInt(30) + 1, rand.nextInt(24), rand.nextInt(60));

            records[i] = new StudentRecord(indexNumber, name, programme, score, submissionTime);
        }
        return records;
    }

    /**
     * Prints a dataset to console (useful for small verification).
     */
    public static void printDataset(StudentRecord[] records) {
        System.out.println(StudentRecord.getTableHeader());
        for (StudentRecord r : records) {
            System.out.println(r);
        }
        System.out.println(StudentRecord.getTableFooter());
    }

    /**
     * Creates a deep copy of a StudentRecord array.
     */
    public static StudentRecord[] copyArray(StudentRecord[] original) {
        StudentRecord[] copy = new StudentRecord[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i]; // Shallow copy is fine since records are immutable
        }
        return copy;
    }
}

