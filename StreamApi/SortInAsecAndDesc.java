package StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortInAsecAndDesc {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,5,5,3,7,4,8);
        List<Integer> sorted = numbers.stream()
                .distinct().sorted(Comparator.reverseOrder()).toList();
        System.out.println(sorted);
    }
}
