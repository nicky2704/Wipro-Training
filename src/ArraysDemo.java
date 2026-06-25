import java.util.Scanner;

public class ArraysDemo {
    public static void main(String[] args) {
        //--------------------------------//
        /* Static Array */
        // int arr[] = {2,5,4,6,7};
        // for(int i = 0;i<arr.length;i++) {
        //     System.out.println(arr[i]);
        // } 
        //---------------------------------//
        /* Dynamic Array */
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter elements: ");
        for (int i = 0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<arr.length;i++)
            System.out.print(arr[i]+" ");
    sc.close();
    }
}
