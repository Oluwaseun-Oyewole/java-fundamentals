package DSA;
import java.util.LinkedList;
import java.util.Queue;

public class JavaQueue {

    // Queue is a FIFO data structure


    // stack use cases
    // keyboard buffer (letters appears on the screen in the order they're typed)
    // used in LinkedLists, PriorityQueues
    // printer queue (Print jobs should be completed in order)

 
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<String>();
        queue.offer("One");
        queue.offer("Two");
        queue.offer("Three");
        queue.offer("Four");
        queue.offer("Five");

        queue.poll();
        queue.poll();

        queue.peek();
        System.err.println(queue);
        System.err.println(queue.isEmpty());
        System.err.println(queue.size());
        System.err.println(queue.contains("Five"));
    }
}
