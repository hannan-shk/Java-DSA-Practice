package newOOPS.inheritance;

public class Animal {

    public int foots;

    public String name;

    Animal(int foots, String name) {
        this.foots = foots;
        this.name = name;
    }

    public void sound() {

        System.out.println("Animal is making sound");

    }

    public void sound2() {
        System.out.printf("%s is making sound", name);
    }

    public void eating() {
        System.out.println("Animal is eating");
    }

}
