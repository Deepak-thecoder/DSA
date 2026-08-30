package StreamApi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLength {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Emma");
        Map<Integer, List<String>> output = names.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(output);
    }
}
