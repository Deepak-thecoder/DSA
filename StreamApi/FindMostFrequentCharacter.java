package StreamApi;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindMostFrequentCharacter {
    public static void main(String[] args) {
        String str = "banana";
        Character output = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),
                        Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse(null);
        System.out.println(output);
    }
}
