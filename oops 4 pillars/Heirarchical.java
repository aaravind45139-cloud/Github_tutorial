class Animal{
    void eats(){
        System.out.println("Animal eats");
    }
}
class Dog extends Animal{
    void barks(){
        System.out.println("Dog barks");
    }
}
class cat extends Animal{
    void meow(){
        System.out.println("cat meow");
    }
}
public class Heirarchical {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.barks();
        d1.eats();


        cat c1 = new cat();
        c1.meow();
        c1.eats();
    }
} 
