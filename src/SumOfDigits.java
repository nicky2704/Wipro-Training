import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();
        int res = 0;
        while(n>0) {
            int rem = n%10;
            res = res + rem;
            n = n/10;
        }
        System.out.println("Sum of digits of the number: "+res);
        sc.close();
    }
}
