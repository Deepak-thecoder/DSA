package Array;

import java.util.Arrays;
import java.util.Scanner;
// Sum of two element will be equals to the target element 
public class SumEquelsToTargetElements {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = in.nextInt();
        }
        int target= in.nextInt();
        int[] result= twoSum(arr,target);
        System.out.println(Arrays.toString(result));

    }
    public static int[] twoSum(int[] arr, int target){
        int[] result = new int[2];
        result[0]=-1;
        result[1]=-1;

        int i=0;
        int j=arr.length-1;
        int currentSum=0;

        while(i<=j){
           currentSum =  arr[i]+arr[j];
            if (currentSum == target){
                result[0] = arr[i];
                result[1] = arr[j];
                break;
            } else if (currentSum > target) {
                j--;
            }
            else {
                i++;
            }
        }
        return result;
    }
}
