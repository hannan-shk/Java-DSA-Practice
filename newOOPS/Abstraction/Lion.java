package newOOPS.Abstraction;

public class Lion extends Animal {

    public Lion(int t, int f) {
        super(t, f);
    }

    @Override
    public void walk() {
        System.out.println("Lion is walking!");
    }

    static public String roar() {
        return "Lion is Roaring";
    }

    @Override
    public void sound() {
        System.out.println("Lion Roars");
    }
}
