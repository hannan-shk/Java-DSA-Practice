package newOOPS.Abstraction;

public class Abstraction {

    static void main() {

        Animal l = new Lion(32);

        l.walk();
        l.sound();
//        l.teeth = 10;
        l.eyes = 1;
        System.out.println(l.eyes);
        System.out.println(l.teeth);

        Animal l2 = new Lion(43);

        l2.eyes = 2;

        System.out.println(l2.eyes);
        System.out.println(l.eyes);


    }

}
