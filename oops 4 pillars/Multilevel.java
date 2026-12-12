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
class Puppy extends Dog{
    void weeps(){
        System.out.println("puppy weeps");
    }
}
public interface Multilevel{
   public static void main(String[] args){
    Puppy p1 = new Puppy();
    p1.weeps();
    p1.barks();
    p1.eats();  
   }   
}
