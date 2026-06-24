import java.util.Scanner;

public class ArmstrongNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int org = sc.nextInt();
        int n = org;
        int res = 0;
        while(n>0) {
            int rem = n % 10;
            res += rem*rem*rem;  //(int) Math.pow(rem, 3);
            n = n / 10;
        }
        System.out.println("Result: "+res);
        if(res == org) {
            System.out.println(org+" is Armstrong Number");
        } else {
            System.out.println(org+" is Not an Armstrong Number");
        }
        sc.close();
    }
}
