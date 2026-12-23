package Abstraction;

abstract class Bird {
    int wings;
    int legs;

    public Bird(int legs, int wings) {
        this.legs = legs;
        this.wings = wings;
    }

    abstract void fly();


    abstract void eat();


}

interface Animal {
    void eat();

    void walk();

    default void sleep() {
        System.out.println("Animal is Sleeping!!");
    }
}

class Lion implements Animal {
    @Override
    public void eat() {
        System.out.println("Lion is Eating!!");
    }

    @Override
    public void walk() {
        System.out.println("Lion is Walking!!");
    }

    @Override
    public void sleep() {
        System.out.println("Lion is Sleeping!!");
    }


}

class Sparrow extends Bird {
    public Sparrow(int legs, int wings) {
        super(legs, wings);
    }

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

        Sparrow s = new Sparrow(2, 2);
        Bird b = new Sparrow(2, 2);

        s.hunt();
        b.eat();
        b.fly();
        doBirdStuff(new Sparrow(2, 2));
        doAnimalStuff(new Lion());

    }

    public static void doBirdStuff(Bird b) {
        b.fly();
        b.eat();
    }

    public static void doAnimalStuff(Animal a) {
        a.eat();
        a.walk();
        a.sleep();
    }

}
