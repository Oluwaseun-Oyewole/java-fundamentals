package DSA;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueues {
    // A FIFO data structure that serves elements with the highest priority first before elements with lower priority
    public static void main(String[] args) {
            Queue<Double> queue = new PriorityQueue<>(Collections.reverseOrder());
            queue.offer(4.0);
            queue.offer(3.5);
            queue.offer(2.0);
            queue.offer(3.0);

            // System.err.println(queue.poll()); 
            // System.err.println(queue.poll());
            // System.err.println(queue.poll());

            while(!queue.isEmpty()){
                System.err.println(queue.poll());
            }
            System.out.println("Peek"+queue.peek());
    }

}
