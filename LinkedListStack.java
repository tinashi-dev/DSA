/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



public class LinkedListStack {

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node top;
    private int size = 0;

    // Insert a value into the stack
    public void push(int value) {

        Node newNode = new Node(value);

        newNode.next = top;
        top = newNode;

        size++;

        System.out.println(value + " added to stack");
    }

    // Remove the top value
    public int pop() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        int removedValue = top.value;

        top = top.next;
        size--;

        return removedValue;
    }

    // Return the top value without removing it
    public int peek() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return top.value;
    }

    // Check whether the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Return the number of elements
    public int getSize() {
        return size;
    }

    // Display the stack
    public void display() {

        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;

        System.out.print("Stack: ");

        while (current != null) {
            System.out.print(current.value + " ");
            current = current.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        LinkedListStack stack = new LinkedListStack();

        stack.push(5);
        stack.push(15);
        stack.push(25);
        stack.push(35);

        stack.display();

        System.out.println("Top value: " + stack.peek());

        System.out.println("Removed: " + stack.pop());

        stack.display();

        System.out.println("Stack size: " + stack.getSize());
    }
}
