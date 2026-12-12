package newOOPS.Abstraction;

abstract public class Animal {

    static public int eyes = 2;

    public int teeth;

    public Animal(int t) {

        this.teeth = t;

    }

    abstract public void walk();

    public void sound() {
        System.out.println("Animal is making Sound");
    }

    ;

}

