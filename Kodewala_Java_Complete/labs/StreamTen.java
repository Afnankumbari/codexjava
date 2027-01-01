import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class StreamTen {
    static Map<String,Long> counts(String text) {
        return text.codePoints().mapToObj(Character::toString)
            .collect(Collectors.groupingBy(s -> s, LinkedHashMap::new, Collectors.counting()));
    }
    public static void main(String[] args) {
        List<Integer> nums = List.of(9, 9, 6, 4, 4);
        List<String> words = List.of("UPI", "card", "pay");
        String text = "swiss";

        // 1. Second distinct maximum
        System.out.println(nums.stream().distinct().sorted(Comparator.reverseOrder())
            .skip(1).findFirst());

        // 2. Frequency in first encounter order
        System.out.println(counts(text));

        // 3. Each repeated value once
        var freq = nums.stream().collect(Collectors.groupingBy(
            n -> n, LinkedHashMap::new, Collectors.counting()));
        System.out.println(freq.entrySet().stream().filter(e -> e.getValue() > 1)
            .map(Map.Entry::getKey).toList());

        // 4. Reverse letters within words, normalizing ordinary spaces
        System.out.println(Arrays.stream("pay by card".split(" +"))
            .map(w -> new StringBuilder(w).reverse().toString())
            .collect(Collectors.joining(" ")));

        // 5. Longest by UTF-16 length
        System.out.println(words.stream().max(Comparator.comparingInt(String::length)));

        // 6. Stable length sort
        System.out.println(words.stream().sorted(Comparator.comparingInt(String::length)).toList());

        // 7. Union retaining encounter order
        System.out.println(Stream.concat(nums.stream(), Stream.of(6, 2)).distinct().toList());

        // 8. First unique code point
        System.out.println(counts(text).entrySet().stream().filter(e -> e.getValue() == 1L)
            .map(Map.Entry::getKey).findFirst());

        // 9. Group by length, sorted keys
        var grouped = words.stream().collect(Collectors.groupingBy(
            String::length, TreeMap::new, Collectors.toList()));
        System.out.println(grouped);

        // 10. Sum of even squares for small inputs
        System.out.println(nums.stream().filter(n -> n % 2 == 0).mapToLong(n -> (long)n*n).sum());
    }
}
