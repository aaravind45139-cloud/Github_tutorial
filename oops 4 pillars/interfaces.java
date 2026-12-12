interface Animal {
    void eats();
}

class Dog implements Animal {
    public void eats() {
        System.out.println("Dog eats");
    }
}

class Cat implements Animal {
    public void eats() {
        System.out.println("Cat eats");
    }
}

public class interfaces {
    public static void main(String[] args) {

        Animal d1 = new Dog();
        d1.eats();

        Animal c1 = new Cat();
        c1.eats();
    }
}
