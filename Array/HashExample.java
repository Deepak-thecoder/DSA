package Array;

import java.util.HashMap;
import java.util.Map;

public class HashExample {
    public static void main(String[] args) { // null-b
        Map<String,String> map = new HashMap<>();
        map.put(null,"A");
        map.put("null","B");
//        map.put("","C");
//        map.put(25,"D");
        System.out.println(map);
    }
}
