import java.util.Scanner;

public class PeerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1; i<n; i++) {
            if(n%i==0) {
                sum += i;
            }
        }
        System.out.println("Sum of factors: "+sum);
        if(sum==n){
            System.out.println(n+" is Perfect Number");
        } else {
            System.out.println(n+" is Not a perfect Number");
        }
        sc.close();
    }
}
