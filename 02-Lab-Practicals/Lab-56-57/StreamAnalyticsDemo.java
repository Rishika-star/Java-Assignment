import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.IntSummaryStatistics;
import java.util.stream.Collectors;

class Student {
    String name;
    String course;
    int marks;

    Student(String name, String course, int marks) {
        this.name = name;
        this.course = course;
        this.marks = marks;
    }
}

public class StreamAnalyticsDemo {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>(Arrays.asList(
            new Student("Anupama", "AI/ML", 92),
            new Student("Rahul", "AI/ML", 85),
            new Student("Priya", "CSE", 88),
            new Student("Aman", "CSE", 76),
            new Student("Riya", "AI/ML", 95)
        ));

        Map<String, Long> courseCount = students.stream()
            .collect(Collectors.groupingBy(
                s -> s.course,
                Collectors.counting()
            ));

        System.out.println("Students Grouped by Course:");
        System.out.println(courseCount);

        double averageMarks = students.stream()
            .collect(Collectors.averagingInt(s -> s.marks));

        System.out.println("Average Marks: " + averageMarks);

        IntSummaryStatistics statistics = students.stream()
            .collect(Collectors.summarizingInt(s -> s.marks));

        System.out.println("Total Students: " + statistics.getCount());
        System.out.println("Total Marks: " + statistics.getSum());
        System.out.println("Minimum Marks: " + statistics.getMin());
        System.out.println("Maximum Marks: " + statistics.getMax());
        System.out.println("Average Marks: " + statistics.getAverage());
    }
}