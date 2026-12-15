import java.util.*;

public class StudentCourseManagement {
    public static void main(String[] args) {
        List<String> courses = List.of("Java", "SQL", "Python", "Web Development");

        Map<Integer, String> students = Map.of(
            101, "Rahul",
            102, "Kiran",
            103, "   ",
            104, "  Arjun  "
        );

        System.out.println("Available courses:");
        courses.forEach(System.out::println);

        System.out.println("Student: " + students.get(102));

        students.forEach((id, name) -> {
            if (name.isBlank()) {
                System.out.println(id + ": Name is blank");
            } else {
                System.out.println(id + ": " + name.strip());
            }
        });

        System.out.println("Welcome! ".repeat(3));

        String courseDetails = String.join("\n", courses);
        courseDetails.lines().forEach(System.out::println);

        try {
            courses.add("Spring Boot");
        } catch (UnsupportedOperationException e) {
            System.out.println("Course list cannot be modified");
        }

        try {
            students.put(105, "Sai");
        } catch (UnsupportedOperationException e) {
            System.out.println("Student map cannot be modified");
        }
    }
}
