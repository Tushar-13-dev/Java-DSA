class Animal {
    void walk(){
        System.out.println(" Animal walks on feet ");
    }
}
class Dog extends Animal{
    void eat(){
        System.out.println("Dog eats bonvita");
    }
}
class puppy extends Dog{
    void sound(){
        System.out.println(" Puppy eats kukudukuu....");
    }
}
public class MultilevelInheritance{
    public static void main(String[] args) {
        puppy p1 = new puppy();
        p1.walk();
        p1.eat();
        p1.sound();
    }
}
