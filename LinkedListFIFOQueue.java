/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



public class LinkedListFIFOQueue {

    class Node {
        int data;
        Node next;

        Node(int value) {
            data = value;
        }
    }

    Node rear = null;
    int count = 0;

    // Insert a value into the queue
    public void enqueue(int value) {

        Node newNode = new Node(value);

        if (rear == null) {

            rear = newNode;
            rear.next = rear;

        } else {

            newNode.next = rear.next;
            rear.next = newNode;
            rear = newNode;
        }

        count++;

        System.out.println(value + " added to queue");
    }

    // Remove the front value
    public int dequeue() {

        if (rear == null) {
            throw new IllegalStateException("Queue is empty");
        }

        Node front = rear.next;
        int removedValue = front.data;

        if (front == rear) {
            rear = null;
        } else {
            rear.next = front.next;
        }

        count--;

        return removedValue;
    }

    // View the front value
    public int peek() {

        if (rear == null) {
            throw new IllegalStateException("Queue is empty");
        }

        return rear.next.data;
    }

    // Display queue elements
    public void display() {

        if (rear == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node current = rear.next;

        System.out.print("Queue: ");

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != rear.next);

        System.out.println();
    }

    public int getSize() {
        return count;
    }

    public static void main(String[] args) {

        LinkedListFIFOQueue queue =
                new LinkedListFIFOQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        System.out.println("Front element: " + queue.peek());

        System.out.println("Removed: " + queue.dequeue());

        queue.enqueue(40);

        queue.display();

        System.out.println("Queue size: " + queue.getSize());
    }
}
