/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



public class CircularDoublyLinkedList {

    class Node {
        int data;
        Node next;
        Node previous;

        Node(int value) {
            data = value;
        }
    }

    Node last = null;

    // Insert a value at the end
    public void add(int value) {

        Node newNode = new Node(value);

        if (last == null) {

            newNode.next = newNode;
            newNode.previous = newNode;
            last = newNode;

        } else {

            Node first = last.next;

            newNode.next = first;
            newNode.previous = last;

            last.next = newNode;
            first.previous = newNode;

            last = newNode;
        }
    }

    // Insert a value at the beginning
    public void addFirst(int value) {

        Node newNode = new Node(value);

        if (last == null) {
            add(value);
            return;
        }

        Node first = last.next;

        newNode.next = first;
        newNode.previous = last;

        first.previous = newNode;
        last.next = newNode;
    }

    // Delete a value
    public void delete(int value) {

        if (last == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = last.next;

        do {

            if (current.data == value) {

                if (current == last && current.next == last) {
                    last = null;
                } else {

                    current.previous.next = current.next;
                    current.next.previous = current.previous;

                    if (current == last) {
                        last = current.previous;
                    }
                }

                return;
            }

            current = current.next;

        } while (current != last.next);

        System.out.println("Value not found");
    }

    // Display in forward direction
    public void displayForward() {

        if (last == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = last.next;

        System.out.print("Forward: ");

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != last.next);

        System.out.println();
    }

    // Display in backward direction
    public void displayBackward() {

        if (last == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = last;

        System.out.print("Backward: ");

        do {
            System.out.print(current.data + " ");
            current = current.previous;
        } while (current != last);

        System.out.println();
    }

    public static void main(String[] args) {

        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        list.displayForward();

        list.addFirst(5);

        list.displayForward();
        list.displayBackward();

        list.delete(20);

        list.displayForward();
    }
}
