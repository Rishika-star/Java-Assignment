
import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        // Collection of numbers
        List<Integer> numbers = Arrays.asList(
            10, 20, 30, 20, 40, 50, 10, 60, 70
        );

        System.out.println("Original List: " + numbers);

        // 1. filter() - Select numbers greater than 30
        System.out.println("\n1. Filter (numbers > 30):");

        numbers.stream()
               .filter(n -> n > 30)
               .forEach(System.out::println);

        // 2. map() - Multiply each number by 2
        System.out.println("\n2. Map (multiply by 2):");

        numbers.stream()
               .map(n -> n * 2)
               .forEach(System.out::println);

        // 3. sorted() - Sort numbers
        System.out.println("\n3. Sorted List:");

        numbers.stream()
               .sorted()
               .forEach(System.out::println);

        // 4. distinct() - Remove duplicates
        System.out.println("\n4. Distinct Numbers:");

        numbers.stream()
               .distinct()
               .forEach(System.out::println);

        // 5. limit() - Get first 4 elements
        System.out.println("\n5. Limit (first 4 elements):");

        numbers.stream()
               .limit(4)
               .forEach(System.out::println);

        // 6. skip() - Skip first 3 elements
        System.out.println("\n6. Skip (first 3 elements skipped):");

        numbers.stream()
               .skip(3)
               .forEach(System.out::println);

        // 7. count() - Count numbers
        long count = numbers.stream()
                            .count();

        System.out.println("\n7. Total Count: " + count);

        // 8. min() - Find minimum number
        Optional<Integer> minimum = numbers.stream()
                                           .min(Integer::compareTo);

        System.out.println("8. Minimum: " + minimum.get());

        // 9. max() - Find maximum number
        Optional<Integer> maximum = numbers.stream()
                                           .max(Integer::compareTo);

        System.out.println("9. Maximum: " + maximum.get());

        // 10. findFirst() - Get first element
        Optional<Integer> first = numbers.stream()
                                         .findFirst();

        System.out.println("10. First Element: " + first.get());

        // 11. anyMatch() - Check if any number is greater than 60
        boolean result = numbers.stream()
                                .anyMatch(n -> n > 60);

        System.out.println("11. Any number greater than 60? " + result);

        // 12. reduce() - Calculate sum
        int sum = numbers.stream()
                         .reduce(0, (a, b) -> a + b);

        System.out.println("12. Sum using Reduce: " + sum);

        // 13. Compare Stream with Traditional Loop
        System.out.println("\n13. Stream vs Traditional Loop");

        // Using Stream
        long evenCountStream = numbers.stream()
                                      .filter(n -> n % 2 == 0)
                                      .count();

        System.out.println("Even Count using Stream: " + evenCountStream);

        // Using Traditional Loop
        int evenCountLoop = 0;

        for (int n : numbers) {
            if (n % 2 == 0) {
                evenCountLoop++;
            }
        }

        System.out.println("Even Count using Loop: " + evenCountLoop);
    }
}
