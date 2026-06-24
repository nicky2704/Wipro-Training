import java.util.Scanner;

public class Cal {
    void add(int a, int b) {
        int Add = a + b;
        System.out.println("Addition: "+Add);
    }
    void sub(int a, int b) {
        int Sub = a - b;
        System.out.println("Subtraction: "+Sub);
    }
    void mul(int a, int b) {
        int Mult = a * b;
        System.out.println("Multiplication: "+Mult);
    }
    void div(int a, int b) {
        int Div = a / b;
        System.out.println("Division: "+Div);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st Number: ");
        int a = sc.nextInt();
        System.out.println("Enter 2nd number: ");
        int b = sc.nextInt();
        Cal o = new Cal();
        o.add(a, b);
        o.sub(a, b);
        o.mul(a, b);
        o.div(a, b);
        sc.close();
    }
}
