class Animal {
    public void eat() {
        System.out.println("Animal is eating");
    }
}
class Bird extends Animal{  
    public void fly() {
        System.out.println("Bird is flying");
    }
}
public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Bird b = new Bird();
        b.eat();
        b.fly();
    }
}
