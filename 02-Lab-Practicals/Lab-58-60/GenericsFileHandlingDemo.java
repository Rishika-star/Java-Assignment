import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

class Box<T> {
    T value;

    Box(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

public class GenericsFileHandlingDemo {
    public static void main(String[] args) throws IOException {
        Box<String> nameBox = new Box<>("Anupama");
        Box<Integer> marksBox = new Box<>(92);

        System.out.println("Generic String Value: " + nameBox.getValue());
        System.out.println("Generic Integer Value: " + marksBox.getValue());

        List<String> students = new ArrayList<>(Arrays.asList(
            "Anupama",
            "Rahul",
            "Priya",
            "Aman"
        ));

        Path filePath = Path.of("02-Lab-Practicals/Lab-58-60/students.txt");

        Files.write(filePath, students);

        System.out.println("\nStudent names written to file.");

        List<String> readStudents = Files.readAllLines(filePath);

        System.out.println("\nStudent Names Read from File:");

        for (String student : readStudents) {
            System.out.println(student);
        }
    }
}