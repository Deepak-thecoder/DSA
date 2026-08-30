package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FlattenExample {
    public static void main(String[] args) {
        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1,2,3),
                Arrays.asList(4,5),
                Arrays.asList(6,7,8)
        );
        List<Integer> list = numbers.stream()
                .flatMap(List::stream).toList();
        System.out.println(list);
    }
}
