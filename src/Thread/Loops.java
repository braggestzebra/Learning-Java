package Thread;

public class Loops {
    public static void main(String[] args) throws InterruptedException{
        //print the main thread
        System.out.println(Thread.currentThread().getName());

        System.out.println("first Loop");
       for (int i = 0; i <= 5; i++) {
           Thread.sleep(1000);
           System.out.println(i);
       }
        System.out.println("\n Second Loop");
        for (int i = 0; i <= 5; i++) {
            System.out.println(i);
        }
    }
}
