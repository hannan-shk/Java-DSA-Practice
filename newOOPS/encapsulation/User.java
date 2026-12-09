package newOOPS.encapsulation;

public class User {

    private String password = "secret7490";

}

class Student {

    private int marks;

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }

    public int getMarks() {
        return marks;
    }

}

class Main {
    public static void main(String[] args) {

        User user = new User();

        System.out.println(user);

        Student s = new Student();

        s.setMarks(100);
        System.out.println(s.getMarks());

    }
}
