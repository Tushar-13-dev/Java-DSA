class MyRunnable implements Runnable{
    public void run(){
        System.out.println("This thread is currently running");
    }
    public class Threadrunn{
        public static void main(String[] args) {
            MyRunnable r1 = new MyRunnable();
            Thread t1 = new Thread();
            t1.run();
        }
    }

}
