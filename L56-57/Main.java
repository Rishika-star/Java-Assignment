
import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

class Student {

    private int id;
    private String name;
    private String course;
    private double marks;

    Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + course + " | " + marks;
    }
}

public class Main {

    public static void main(String[] args) {

        // Student Records
        List<Student> students = Arrays.asList(
            new Student(101, "Aman", "CSE", 85),
            new Student(102, "Priya", "IT", 72),
            new Student(103, "Rahul", "CSE", 35),
            new Student(104, "Neha", "IT", 90),
            new Student(105, "Karan", "CSE", 65),
            new Student(106, "Simran", "ECE", 30),
            new Student(107, "Arjun", "ECE", 55)
        );

        System.out.println("===== ALL STUDENTS =====");

        students.forEach(System.out::println);

        // 1. Collectors.toList()
        List<String> studentNames = students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println("\n1. Student Names (toList):");
        System.out.println(studentNames);

        // 2. Collectors.toSet()
        Set<String> courses = students.stream()
                .map(Student::getCourse)
                .collect(Collectors.toSet());

        System.out.println("\n2. Unique Courses (toSet):");
        System.out.println(courses);

        // 3. Collectors.joining()
        String names = students.stream()
                .map(Student::getName)
                .collect(Collectors.joining(", "));

        System.out.println("\n3. Names using joining():");
        System.out.println(names);

        // 4. Collectors.groupingBy()
        Map<String, List<Student>> groupedStudents =
                students.stream()
                .collect(Collectors.groupingBy(Student::getCourse));

        System.out.println("\n4. Students Grouped by Course:");

        groupedStudents.forEach((course, studentList) -> {
            System.out.println(course + ":");
            studentList.forEach(System.out::println);
        });

        // 5. Collectors.partitioningBy()
        Map<Boolean, List<Student>> result =
                students.stream()
                .collect(Collectors.partitioningBy(
                    s -> s.getMarks() >= 40
                ));

        System.out.println("\n5. Pass Students:");

        result.get(true).forEach(System.out::println);

        System.out.println("\nFail Students:");

        result.get(false).forEach(System.out::println);

        // 6. Collectors.counting()
        Map<String, Long> courseCount =
                students.stream()
                .collect(Collectors.groupingBy(
                    Student::getCourse,
                    Collectors.counting()
                ));

        System.out.println("\n6. Student Count in Each Course:");
        System.out.println(courseCount);

        // 7. Collectors.summarizingDouble()
        DoubleSummaryStatistics stats =
                students.stream()
                .collect(Collectors.summarizingDouble(
                    Student::getMarks
                ));

        System.out.println("\n7. Marks Analytics:");

        System.out.println("Total Students: " + stats.getCount());
        System.out.println("Total Marks: " + stats.getSum());
        System.out.println("Average Marks: " + stats.getAverage());
        System.out.println("Minimum Marks: " + stats.getMin());
        System.out.println("Maximum Marks: " + stats.getMax());

        // 8. Average Marks in Each Course
        Map<String, Double> courseAverage =
                students.stream()
                .collect(Collectors.groupingBy(
                    Student::getCourse,
                    Collectors.averagingDouble(Student::getMarks)
                ));

        System.out.println("\n8. Average Marks by Course:");
        System.out.println(courseAverage);
    }
}
