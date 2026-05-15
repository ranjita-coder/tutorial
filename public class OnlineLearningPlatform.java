import java.util.*;

class Course {
    int id;
    String name;

    Course(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Student {
    String name;
    List<Course> enrolledCourses = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    void enrollCourse(Course course) {
        enrolledCourses.add(course);
        System.out.println("Enrolled in: " + course.name);
    }

    void viewEnrolledCourses() {
        if (enrolledCourses.isEmpty()) {
            System.out.println("No courses enrolled.");
        } else {
            System.out.println("Enrolled Courses:");
            for (Course c : enrolledCourses) {
                System.out.println("- " + c.name);
            }
        }
    }
}

public class OnlineLearningPlatform {

    static List<Course> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        courses.add(new Course(1, "Java Programming"));
        courses.add(new Course(2, "Web Development"));
        courses.add(new Course(3, "Data Structures"));

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(name);

        int choice;
        do {
            System.out.println("\n1. View Courses");
            System.out.println("2. Enroll Course");
            System.out.println("3. View Enrolled Courses");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (Course c : courses) {
                        System.out.println(c.id + ". " + c.name);
                    }
                    break;

                case 2:
                    System.out.print("Enter Course ID to enroll: ");
                    int id = sc.nextInt();
                    for (Course c : courses) {
                        if (c.id == id) {
                            student.enrollCourse(c);
                        }
                    }
                    break;

                case 3:
                    student.viewEnrolledCourses();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);
    }
}
