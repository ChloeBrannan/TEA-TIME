package org.example;

public class AppTest {
    public static void main(String[] args) {
        testQueueSize();
        testQueueFull();
    }

    public static void testQueueSize() {
        QueueTees queue = new QueueTees(5);
        queue.enqueue(new Puppy());
        if (queue.size() == 1) {
            System.out.println("testQueueSize passed");
        } else {
            System.out.println("testQueueSize failed");
        }
    }

    public static void testQueueFull() {
        QueueTees queue = new QueueTees(1);
        queue.enqueue(new Puppy());
        queue.enqueue(new Kitty());

        if (queue.size() == 1) {
            System.out.println("testQueueFull passed");
        } else {
            System.out.println("testQueueFull failed");
        }
    }
}