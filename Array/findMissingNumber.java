package Array;

public class findMissingNumber {
    public static int findMissing(int[] nums){
        int n = nums.length + 1; // since one number is missing
        int totalSum = n * (n + 1) / 2; // sum
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        return totalSum - actualSum; // missing number
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6}; // Missing number is 3
        int missingNumber = findMissing(arr);
        System.out.println("The missing number is: " + missingNumber);
    }
}
