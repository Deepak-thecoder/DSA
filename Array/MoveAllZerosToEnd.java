package Array;

import java.util.Arrays;

public class MoveAllZerosToEnd {
    public static int[] moveZeros(int[] nums){
        int pos=0;
        for(int i = 0; i< nums.length;i++){
            if(nums[i] != 0){
                nums[pos] = nums[i];
                pos++;
            }
        }
        while(pos< nums.length){
            nums[pos]= 0;
            pos++;
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {1,0,3,0,0,5};
        int[] result = moveZeros(nums);
        System.out.println(Arrays.toString(result));
    }
}
