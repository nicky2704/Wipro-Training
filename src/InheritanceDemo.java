class Animal {
    public void eat1() {
        System.out.println("Animal is eating");
    }
    public void sleep1() {
        System.out.println("Animal is sleeping");
    }
}
class Bird extends Animal{  
    public void eat() {
        System.out.println("Bird is eating");
    }
    public void sleep() {
        System.out.println("bird is sleeping");
    }
    public void fly() {
        System.out.println("bird is flying");
    }
}
public class InheritanceDemo {
    public static void main(String[] args) {
        Bird b = new Bird();
        b.eat1();
        b.sleep1();
        b.eat();
        b.sleep();
        b.fly();
    }
}
