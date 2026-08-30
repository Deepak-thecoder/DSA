package Array;

public class MergeTwoSortedArray {
    public static int[] mergeTwoSortedArrays(int[] arr1, int[] arr2){
        int[] merged = new int[arr1.length + arr2.length];
        int i,j,k=0;
        i=0;
        j=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i] < arr2[j]) {
                merged[k] = arr1[i];
                i++;
            }
            else{
                merged[k]= arr2[j];
                j++;
            }
            k++;

        }
        while(i<arr1.length){
            merged[k]=arr1[i];
            i++;
            k++;
        }
        while(j<arr2.length){
            merged[k]=arr2[j];
            j++;
            k++;
        }

        return merged;
    }
    public static void main(String[] args) {
        int[] arr1 = {1,3,5,7};
        int[] arr2 = {2,4,6,8};
        int[] result = mergeTwoSortedArrays(arr1,arr2);
        for(int num: result){
            System.out.print(num+" ");
    }
    }
}
