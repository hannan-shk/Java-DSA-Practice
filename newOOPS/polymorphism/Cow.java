package newOOPS.polymorphism;

public class Cow extends Animal {

    Cow() {
    }

    @Override
    void sound() {
        System.out.println("Cow is mowing");
    }

    void eat() {
        System.out.println("Cow is munching");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat is meowing");
    }

    void eat() {
        System.out.println("Cat is eating");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog is barking");
    }

    void eat() {
        System.out.println("Dog is eating");
    }
}

