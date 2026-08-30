package StreamApi;

import java.util.Arrays;
import java.util.List;

public class FindStringStrtWithSpecCharacter {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Banana","Apple","Avacado","Orange","Mango");
        List<String> count = fruits.stream().filter(fr -> fr.startsWith("A")).toList();
        System.out.println(count);
    }
}
