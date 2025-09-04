package Math.Dsa;

import java.util.Scanner;

public class isSorted {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array");
        int n=sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // print array
        System.out.println("Array elements are:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }


        for(int i=0; i<n-1; i++){
            if(arr[i]>arr[i-1]){
                System.out.println("array is sorted");
            }else{
                System.out.println("array is not sorted");
            }

        }

    }
}
