class Vehical {
    void run(){
        System.out.println("Vehical run at full speed");
    }
}
class car extends Vehical {
    void model(){
        System.out.println("The car model is FZ-s");
    }
}
class bike extends Vehical{
    void Stunt(){
        System.out.println("bike do stunts");
    }
}
public class Hierarchical{
    public static void main(String[] args) {
        car c1 = new car();
        c1.model();
        c1.run();
        bike b1 = new bike();
        b1.run();
        b1.Stunt();

    }
}
