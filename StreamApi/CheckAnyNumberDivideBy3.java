package StreamApi;

import java.util.Arrays;
import java.util.List;

public class CheckAnyNumberDivideBy3 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,10,9);
        boolean match = numbers.stream().anyMatch(n -> n % 3 == 0);
        System.out.println(match);
    }
}
