class AutoMobile {
    void engine() {
        System.out.println("All automobile have engine");
    }
}
class Car extends AutoMobile {
    void wheels() {
        System.out.println("Cars have 4 wheels");
    }
}
class Audi extends Car {
    void origin() {
        System.out.println("The origin country of Audi is Germany");
    }
}
public class MultilevelInheritance {
    public static void main(String[] args) {
        Audi a = new Audi();
        a.engine();
        a.wheels();
        a.origin();
    }
}
