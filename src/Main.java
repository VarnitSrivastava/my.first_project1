import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();
    static List<Course> courses = new ArrayList<>();
    static List<Enrollment> enrollments = new ArrayList<>();

    static int studentIdCounter = 1;
    static int courseIdCounter = 1;

    public static void main()
    {
        while (true) {
            System.out.println("\n--- LearnTrack Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. View Enrollments");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addCourse();
                case 3 -> enrollStudent();
                case 4 -> viewEnrollments();
                case 5 -> {
                    System.out.println("Exiting LearnTrack...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        Student student = new Student(studentIdCounter++, name);
        students.add(student);
        System.out.println("Student added successfully.");
    }

    static void addCourse() {
        System.out.print("Enter course title: ");
        String title = sc.nextLine();
        Course course = new Course(courseIdCounter++, title);
        courses.add(course);
        System.out.println("Course added successfully.");
    }

    static void enrollStudent() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        Student student = students.stream()
                .filter(s -> s.getId() == studentId)
                .findFirst()
                .orElse(null);

        Course course = courses.stream()
                .filter(c -> c.getId() == courseId)
                .findFirst()
                .orElse(null);

        if (student == null || course == null) {
            System.out.println("Student or Course not found!");
            return;
        }

        enrollments.add(new Enrollment(student, course));
        System.out.println("Student enrolled successfully.");
    }

    //this method is use for print the fields
    static void viewEnrollments() {
        System.out.println("\n--- Enrollments ---");
        for (Enrollment e : enrollments) {
            System.out.println(
                    e.getStudent().getName() + " enrolled in " + e.getCourse().getTitle()
            );
        }
    }
}
