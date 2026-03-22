/*This code implements a circular queue data structure in Java using an array.
It provides methods to add (enqueue) and remove (dequeue) elements, check if the queue is empty or full, and view the front element.
The main method demonstrates basic queue operations and handles overflow and underflow cases. */

public class queue {
    private final int[] data;
    private int front;
    private int rear;

    public queue(int size) {
        data = new int[size];
        front = -1;
        rear = -1;
    }

    // check if the queue is empty
    public boolean isEmpty() {
        return front == -1;
    }
    // check if the queue is full
    public boolean isFull() {
        return (rear + 1) % data.length == front;
    }
    // add an element to the queue
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue overflow");
            return;
        }
        if (isEmpty()) {
            front = 0;
        }
        rear = (rear + 1) % data.length;
        data[rear] = value;
    }

    // remove an element from the queue
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue underflow");
            return -1;
        }
        int value = data[front];
        if (front == rear) { // Queue is now empty
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % data.length;
        }
        return value;
    }
    // get the front element of the queue
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return data[front];
    }

    public static void main(String[] args) {
        queue q = new queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        // print the queue
        System.out.println("Queue front element is: " + q.peek());

        System.out.println("Dequeued element is: " + q.dequeue());
        System.out.println("Is queue empty? " + q.isEmpty());
        System.out.println("Is queue full? " + q.isFull());

        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60); // This will show overflow
        System.out.println("Front element after enqueueing 40 and 50: " + q.peek());

        q.dequeue();
        System.out.println("Front element after dequeueing: " + q.peek());
    }
}
