package Abstraction;

abstract class Bird {

    abstract void fly();


    abstract void eat();


}

class Sparrow extends Bird {
    @Override
    void fly() {
        System.out.println("Sparrow flying");
    }

    @Override
    void eat() {
        System.out.println("Sparrow eating");
    }

    void hunt() {
        System.out.println("Sparrow hunting");
    }
}

public class Main {

    static void main() {

        Sparrow s = new Sparrow();
        Bird b = new Sparrow();

        s.hunt();
        b.eat();
        b.fly();

    }

}
