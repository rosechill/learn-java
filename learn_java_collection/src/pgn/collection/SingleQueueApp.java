package pgn.collection;

import pgn.collection.collection.SingleQueue;

import java.util.Queue;

public class SingleQueueApp {
    public static void main(String[] args) {

        Queue<String> queue = new SingleQueue<>();
        System.out.println(queue.size());

        queue.offer("aa");
        queue.offer("bb");
        queue.offer("cc");

        System.out.println(queue.size());
        System.out.println(queue.poll());
        System.out.println(queue.poll());

        System.out.println(queue.size());

    }
}
