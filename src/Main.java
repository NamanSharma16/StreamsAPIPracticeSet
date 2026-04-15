import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        1. filter even number
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> even = numbers.stream().filter(x -> (x % 2 == 0)).toList();
        System.out.println(even);

//        2. Find the maximum number from a list of integers.

//        List<Integer> numbers1 = Arrays.asList(10, 20, 30, 40, 50);
//        System.out.println(
//                numbers1.stream()
//                .max(Integer::compare)
//                .orElseThrow()
//        );

//        3. Sort a list of integers in descending order.

//        List<Integer> numbers = Arrays.asList(3, 5, 1, 4, 2);
//        List<Integer> reversed = numbers.stream().sorted(Comparator.reverseOrder()).toList();
//        System.out.println(reversed);

//        4. Count strings starting with a specific prefix, e.g., “A”.
//        List<String> names = Arrays.asList("Alice", "Bob", "Annie", "Alex", "Charlie");
//        long ctr = names.stream().filter(x->x.startsWith("A")).count();
//        System.out.println(ctr);

//        5. convert list to uppercase.
//            List<String> names = Arrays.asList("java", "stream", "api");
//            List<String> upperCase=names.stream().map(String::toUpperCase).toList();

//        6.Calculate the sum of all numbers in a list.

//                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
//        System.out.println(numbers.stream().mapToInt(Integer::intValue).sum());

//        7. Check if any string contains a substring
//        List<String> strings = Arrays.asList("Java", "Stream API", "Lambda");
//        System.out.println(strings.stream()
//                .anyMatch(x->
//                        x.contains("API")));


//        8. maximum vowels
//        Find the word with the most vowels in a list.
        // each word -> calculate vowels
        //compare words/vowels with other words
        //find the maximum
//

        /* 9.
         * */
    }
}