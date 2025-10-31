package Thread;

// you can define multiple class but public is only one
    class MyThread extends Thread{
        public void run(){
            //System.out.println("run method"+Thread.currentThread().getName());
            for (int i = 0; i <= 5; i++) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+": "+i);
            }
        }
    }
public class ThreadLoops {
    public static void main(String[] args){
        System.out.println( "main method"+Thread.currentThread().getName());
        MyThread myThread = new MyThread();
        myThread.start(); // start will call the run from class MyThread

        MyThread myThread2 = new MyThread();
        myThread2.start();

        //main thread order its job and continues it job while child thread start its job
        System.out.println( 5+6+7);
        System.out.println("main thread continues its job");
        System.out.println("main thread ends its job");

    }
}
