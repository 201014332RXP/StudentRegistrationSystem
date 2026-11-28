import java.util.ArrayList;

public class StudentRegistration {
    private static final int MAX_NAME_LENGTH = 50;
    private static final int MIN_AGE = 1;
    private static final int MAX_AGE = 120;
    private static final double MIN_GRADE = 0;
    private static final double MAX_GRADE = 100;

    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, int age, double grade) {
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
            throw new IllegalArgumentException("Grade must be between " + (int) MIN_GRADE + " and " + (int) MAX_GRADE + ".");
        }
        if (isDuplicate(cleanName)) {
            throw new IllegalArgumentException("Student \"" + cleanName + "\" is already registered.");
        }

        Student student = new Student(cleanName, age, grade);
        students.add(student);

        System.out.println("Student Added!");
        System.out.println(student);
    }

    private boolean isDuplicate(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public void displayStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void tryAddStudent(String name, int age, double grade) {
        try {
            addStudent(name, age, grade);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        StudentRegistration registration = new StudentRegistration();
        registration.tryAddStudent("", -5, 150);
        registration.tryAddStudent("John", 20, 85);
        registration.tryAddStudent("John", 20, 85);
        registration.tryAddStudent(null, 20, 85);
        registration.displayStudents();
    }
}
