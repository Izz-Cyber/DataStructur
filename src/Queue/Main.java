package Queue;

import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) {
        SLinkedQueue<Integer> lQueue = new SLinkedQueue<Integer>();
        DLinkedQueue<Integer> dQueue = new DLinkedQueue<Integer>();
        ArrayDeque<Integer> aQueue = new ArrayDeque<Integer>();
        
        lQueue.enqueue(1);
        lQueue.enqueue(2);
        lQueue.enqueue(3);
        lQueue.enqueue(4);
        lQueue.enqueue(5);
        System.out.println("The front is: " + lQueue.front());

        while(!lQueue.isEmpty()){
            System.out.println("element removed: " + lQueue.dequeue());
        }

    }
}
