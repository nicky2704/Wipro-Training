//Two Largest and Two Smallest elements in Array

import java.util.Arrays;
import java.util.Scanner;

public class LargestAndSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elements: ");
        for(int i=0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println("Smallest: "+arr[0] +","+arr[1]);
        System.out.println("Largest: "+arr[n-1]+","+arr[n-2]);
        sc.close();
    }
}
