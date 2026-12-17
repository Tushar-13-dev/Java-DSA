 class animal {
    void eat(){
        System.out.println("Animal eat Grass");

    }
}
class dog extends animal{
    void bark(){
        System.out.println("The Dog barks at people");
    }
}
public class singalInheritance{
 public static void main(String[] args) {

     dog d1 = new dog();
     d1.eat();
     d1.bark();

 }
}

