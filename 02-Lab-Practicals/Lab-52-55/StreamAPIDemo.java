import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIDemo {
    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>(
            Arrays.asList(5, 2, 8, 1, 6, 3, 10, 7, 4, 9)
        );

        System.out.println("Original List: " + numbers);

        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());

        System.out.println("Even Numbers: " + evenNumbers);

        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());

        System.out.println("Squares: " + squares);

        List<Integer> sortedNumbers = numbers.stream()
            .sorted()
            .collect(Collectors.toList());

        System.out.println("Sorted Numbers: " + sortedNumbers);

        System.out.println("Numbers using forEach:");
        numbers.stream().forEach(n -> System.out.print(n + " "));

        long count = numbers.stream()
            .filter(n -> n > 5)
            .count();

        System.out.println("\nNumbers greater than 5: " + count);

        int sum = numbers.stream()
            .reduce(0, (a, b) -> a + b);

        System.out.println("Sum of Numbers: " + sum);
    }
}