package Array;

import java.util.Arrays;
import java.util.HashSet;

public class FindDuplicateElement {

    public static void findDuplicate(int[] nums){
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();


        for(int num:nums){
            if(!seen.add(num)){
                duplicates.add(num);
            }
        }
        System.out.println(duplicates);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,4,5,2,1,3,4};
        findDuplicate(arr);
    }
}
