package newOOPS.classAndObjects;

class ClassAndObjects {

    static void main() {
        System.out.println("Hello World!");

        Car car1 = new Car();

        Car car2 = new Car();

        car1.brand = "BMW";
        car1.color = "Black";
        car1.drive();

        car2.brand = "Mercedes";
        car2.drive();

        Student s1 = new Student(25, "Hannan", 60);


//        System.out.println(s1);


        s1.study();
        System.out.println(s1.sayHello());
        test();


    }

    static void test() {
        System.out.println("Testing");
    }

}

class Car {
    String brand;
    String color;

    void drive() {
        System.out.printf("Driving the %s car!\n", brand);
    }
}

class Student {
    String name;
    int age;

    static int count;
//
//    final int id = 03;

//    Default Consturctor

    Student() {
        System.out.println("Constructor Called!");
    }

    Student(int age, String name, int count) {
        this.age = age;
        this.name = name;
        this.count = count;

    }

    void study() {
        System.out.printf("%s is studying\n", this.name);
        System.out.println(count);
    }

    String sayHello() {
        return "Hello " + this.name;
    }

}
