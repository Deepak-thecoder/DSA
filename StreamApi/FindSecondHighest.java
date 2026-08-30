package StreamApi;

import java.util.*;
import java.util.stream.Collectors;

public class FindSecondHighest {
    public static void main(String[] Args){
        List<Integer> numbers = Arrays.asList(10,20,80,20,30,45,58,52,25,45,90);
        Integer secondHighest = numbers.stream()
                .distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow(null);
        System.out.println("Second Highest Number : "+ secondHighest);
    }
}
