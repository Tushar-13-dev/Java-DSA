 class mamel  {
    void sound(){
        System.out.println("The mamel makes weird sound");

    }
}
class lepord extends mamel{
    void sound(){
        System.out.println("Lepord makes cute sound ");
    }
}
public class MethodOverriding{
    public static void main(String[] args) {
        mamel m1 = new lepord();
        m1.sound();
    }
}

