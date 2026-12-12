abstract class Animal{
   abstract void eats();
}
class Dog extends Animal{
    void eats(){
        System.out.println("Animal eats");
    }
}
class Cat extends Animal{
    void eats(){
        System.out.println("Cat eats");
    }
}
public class abstraction {
    public static void main(String[] args) {
        Dog d1=new Dog();
        d1.eats();

        Cat c1=new Cat();
        c1.eats();
    }
}
