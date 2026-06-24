

public class MethodOverloading {
    void add(int a, int b) {
        System.out.println(a+b);
    }
    void add(int a, int b, int c) {
        System.out.println(a+b+c);
    }
    void add(double x, double y) {
        System.out.println(x+y);
    }
    public static void main(String[] args) {
        MethodOverloading m = new MethodOverloading();
        m.add(2,5);
        m.add(7,9,10);
        m.add(56.9,2.7);
    }
}
