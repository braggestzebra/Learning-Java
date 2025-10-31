package Thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GivingNameToThread implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i <= 5; i++) {
            try {
                Thread.sleep(2000);
                System.out.println(Thread.currentThread().getName()+": "+i);
            } catch (InterruptedException e) {

            }
        }
    }
    public static void main(String[] args){
        System.out.println( Thread.currentThread().getName() + " let's start this shit");
        MyRunnableThread runnable1 = new MyRunnableThread();
        MyRunnableThread runnable2 = new MyRunnableThread();

        Thread childThread1 = new Thread(runnable1, "child thread 1");
        childThread1.start();

        Thread childThread2 = new Thread(runnable2, "child thread 2");
        childThread2.start();

        System.out.println(Thread.currentThread().getName() +" it is running right now");
        System.out.println(Thread.currentThread().getName() +" main thread ends its job");
    }
}
