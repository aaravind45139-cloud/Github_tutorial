class Animal{
    void eats(){
        System.out.println("Animal eats");
    }
}
class Dog extends Animal{
    void barks(){
        System.out.println("Dogs barks");
    }
}
public class Inheritance {
    public static void main(String[] args) {
      Dog d1 = new Dog();
      d1.barks();
      d1.eats();  
    }
}
