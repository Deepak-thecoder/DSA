package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinAllStrings {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Banana","Apple","Avacado","Orange","Mango");
        String joined = fruits.stream().collect(Collectors.joining(",","[","]"));
        System.out.println(joined);
    }
}
