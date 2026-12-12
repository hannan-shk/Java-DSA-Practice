package newOOPS.Abstraction;

public class Lion extends Animal {

    public Lion(int t) {
        super(t);
    }

    @Override
    public void walk() {
        System.out.println("Lion is walking!");
    }

    @Override
    public void sound() {
        System.out.println("Lion Roars");
    }
}
