package DSA;

import java.util.LinkedList;

/*
 * A LinkedList stores nodes in 2 parts (value and address to the next node)
 * Nodes are stored in non-consecutive memory locations
 * Elements are linked using pointers
 * LinkedList can singly or doubly(this contain a values, a node address with the next and prev address)
 * 
 * 
 * USES
 * GPS navigation
 * Music playlist
 * Implement Stack/Queue
 */

public class JavaLinkedLists {
    // for insertion and deletion O(1)
    // for search O(N)

    public static void main(String[] args) {


            LinkedList<String> linkedList = new LinkedList<String>();
            // linkedList as a stack
            // linkedList.push("A");
            // linkedList.push("B");
            // linkedList.push("C");
            // linkedList.push("D");
            // // linkedList.push("E");
            // linkedList.push("F");
            // linkedList.pop();

            // LinkedList as a queue
            linkedList.offer("A");
            linkedList.offer("B");
            linkedList.offer("C");
            linkedList.offer("D");
            // linkedList.push("E");
            linkedList.offer("F");

            // add and remove element from a linkedList
            linkedList.add(4, "E");
            linkedList.remove("E");

            linkedList.addFirst("S");
            linkedList.addLast("G");
            

            System.err.println(linkedList.peekFirst());
            System.err.println(linkedList.peekLast());

            System.err.println(linkedList);
        
    }

}
