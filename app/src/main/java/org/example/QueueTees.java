package org.example;

public class QueueTees {
    private Cutie[] elements;
    private int count;
    private int capacity;

    public QueueTees(int capacity) {
        this.capacity = capacity;
        this.elements = new Cutie[capacity];
        this.count = 0;
    }

    public void enqueue(Cutie cutie) {
        if (count == capacity) {
            System.out.println("The queue is full.");
            return;
        }
        elements[count] = cutie;
        count++;
    }

    public Cutie dequeue() {
        if (count == 0) return null;

        Cutie first = elements[0];
        for (int i = 0; i < count - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[count - 1] = null;
        count--;
        return first;
    }

    public int size() {
        return count;
    }
}