package StreamApi;

import java.util.Arrays;
import java.util.List;

public class CheckAllElementPositive {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,-1,10,15,20,25);
        boolean match = numbers.stream().allMatch(n -> n > 0);
        System.out.println(match);
    }
}
