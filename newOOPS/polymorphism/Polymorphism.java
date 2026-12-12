package newOOPS.polymorphism;

public class Polymorphism {

    static void main() {

        Cow c1 = new Cow();

//        c1.sound();

        Animal a1 = new Cow();
        Animal a2 = new Dog();
        Animal a3 = new Cat();

//        a2.sound();

        Animal animals[] = {new Dog(), new Cow(), new Cat()};

        for (Animal animal : animals) {
            animal.sound();
            animal.walk();
        }

    }


}
