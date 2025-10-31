package Thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;



public class MultiExecutorServiceDemo {
        public static void main(String[] args) {
            ExecutorService executor = Executors.newFixedThreadPool(2);//pool means groups define in (how many)
            Runnable task1 = () -> {
                for (int i = 0; i <= 5; i++) {
                    try {
                        Thread.sleep(2000);
                    }catch(InterruptedException e){
                        throw new RuntimeException(e);
                    }
                    System.out.println(Thread.currentThread().getName() + " " + i);

                }
                // ExecutorService executor = Executors.mew
            };
            Runnable task2 = () -> {
                for (int i = 0; i <= 5; i++) {
                    try {
                        Thread.sleep(2000);
                    }catch(InterruptedException e){
                        throw new RuntimeException(e);
                    }
                    System.out.println(Thread.currentThread().getName() + ":: " + (i * i)); // we separete the task by ::

                }
                // ExecutorService executor = Executors.mew
            };
            executor.submit(task1);
            executor.submit(task2);
        }
    }


