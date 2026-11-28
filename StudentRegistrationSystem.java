import java.util.ArrayList;

public class StudentRegistration {
    private static final int MAX_NAME_LENGTH = 50;
    private static final int MIN_AGE = 1;
    private static final int MAX_AGE = 120;
    private static final double MIN_GRADE = 0;
    private static final double MAX_GRADE = 100;

    private static final ArrayList<String> studentNames = new ArrayList<>();
    private static final ArrayList<String> studentRecords = new ArrayList<>();

    public static void addStudent(String name, int age, double grade) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be null or empty.");
        }
        String cleanName = name.trim();
        if (cleanName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("Name must be at most " + MAX_NAME_LENGTH + " characters.");
        }
        if (!cleanName.matches("[\\p{L} .'-]+")) {
            throw new IllegalArgumentException("Name contains invalid characters.");
        }
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException("Age must be between " + MIN_AGE + " and " + MAX_AGE + ".");
        }
        if (Double.isNaN(grade) || grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        for (String existing : studentNames) {
            if (existing.equalsIgnoreCase(cleanName)) {
                throw new IllegalArgumentException("Student \"" + cleanName + "\" is already registered.");
            }
        }

        studentNames.add(cleanName);
        studentRecords.add("Name: " + cleanName + ", Age: " + age + ", Grade: " + grade);

        System.out.println("Student Added!");
        System.out.println("Name: " + cleanName);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }

    public static void displayStudents() {
        for (String record : studentRecords) {
            System.out.println(record);
        }
    }

    private static void tryAdd(String name, int age, double grade) {
        try {
            addStudent(name, age, grade);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        tryAdd("", -5, 150);
        tryAdd("John", 20, 85);
        tryAdd("John", 20, 85);
        displayStudents();
    }
}