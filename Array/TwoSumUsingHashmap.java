package Array;

import java.util.HashMap;
import java.util.Map;

public class TwoSumUsingHashmap {
    public static int[] twoSum(int[] nums, int target){
        Map<Integer, Integer> result= new HashMap<>();
        for(int i=0; i<nums.length;i++){
            int complement = target - nums[i];
           if(result.containsKey(complement)){
               return new int[] {complement,nums[i]};
           }
           else{
               result.put(nums[i],i);
           }
        }      // 1,1,2,3,2,4,5,3
        return new int[] {};
    }
    public static void main(String[] args) {

            int[] nums={1,3,4,8,4};
            int target = 8;
            int[] output = TwoSumUsingHashmap.twoSum(nums,target);
        System.out.println("Indices : "+output[0]+" "+output[1]);
    }
}
