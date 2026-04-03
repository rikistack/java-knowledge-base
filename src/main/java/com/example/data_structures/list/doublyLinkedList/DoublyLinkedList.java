package com.example.data_structures.list.doublyLinkedList;

public class DoublyLinkedList {

    private Node head;
    private Node tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.head == null && this.tail == null;
    }

    public void addFirst(int data) {
        if (isEmpty()) {
            head = tail = new Node(data);
        } else {
            Node newNode = new Node(data, head, null);
            head.setPrev(newNode);
            head = newNode;
        }
        size++;
    }

    public void addLast(int data) {
        if (isEmpty()) {
            addFirst(data);
        } else {
            Node newNode = new Node(data, null, tail);
            tail.setNext(newNode);
            tail = newNode;
            size++;
        }
    }

    public String toStringForward() {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        while (current != null) {
            sb.append(current.getData()).append(" <-> ");
            current = current.getNext();
        }
        sb.append("null");
        return sb.toString();
    }

    public String toStringBackward() {
        StringBuilder sb = new StringBuilder();
        Node current = tail;
        while (current != null) {
            sb.append(current.getData()).append(" <-> ");
            current = current.getPrev();
        }
        sb.append("null");
        return sb.toString();
    }

}
