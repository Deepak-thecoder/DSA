package Array;

import java.util.Scanner;
// separate the even and odd
public class PrintEvenOdd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = in.nextInt();
        }

        int countEven=0;
        int countOdd=0;

        for(int i=0; i<n; i++){
            if(arr[i]%2==0){
                countEven++;
            }
            else {
                countOdd++;
            }
        }
        System.out.println(countEven);
        System.out.println(countOdd);

        if(countEven>0){
            for (int i=0; i<n; i++){
                if(arr[i]%2==0){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
        if(countOdd>0){
            for (int i=0; i<n; i++){
                if(arr[i]%2 != 0){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
    }
}
