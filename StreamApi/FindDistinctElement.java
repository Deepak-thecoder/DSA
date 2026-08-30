package StreamApi;

import java.util.Arrays;
import java.util.List;

public class FindDistinctElement {
    public static void main(String[] args) {
       List<Integer> numbers = Arrays.asList(1, 6, 2, 4, 5, 3, 1, 2, 3);
       List<Integer> distinctNumbers = numbers.stream().distinct().toList();
       System.out.println(distinctNumbers);
    }
}
