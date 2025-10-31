package Collection;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class IntegerQueue {
    public static void main(String[] args) {
       // Queue<Integer> queue = new PriorityQueue<>(); //collections.reverseorder
        Queue<Integer> queue = new ArrayDeque<>(); // will add the data as it is entered
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);
        queue.add(100);
        queue.add(60);
        queue.add(70);
        queue.add(180);
        queue.add(290);
        queue.add(5);

        //System.out.println(queue.peek()); // will peek the first element
        System.out.println("Printing all the elements of Queue");
        Iterator<Integer> iterator = queue.iterator(); //<Integer> mean iterator will take it as an integer
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println(queue.size()); // will return the size of the queue
        System.out.println(queue.isEmpty()); // will check if the queue is empty
        //System.out.println(queue.remove(0));// will remove the first element
        //System.out.println(queue.contains(10)); // will check if the queue has 10 in the queue
        //System.out.println(queue.remove());
        //System.out.println(queue.remove());

    }
}
