package newOOPS.Abstraction;

abstract public class Animal {

    final int fangs;

    static public int eyes = 2;

    public int teeth;

    public Animal(int t, int f) {

        this.teeth = t;
        this.fangs = f;

    }

    abstract public void walk();

    public void sound() {
        System.out.println("Animal is making Sound");
    }

    ;

}

