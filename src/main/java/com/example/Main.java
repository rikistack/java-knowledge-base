package com.example;

import com.example.data_structures.list.doublyLinkedList.DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addFirst(10);
        list.addFirst(20);
        list.addFirst(30);
        list.addLast(40);
        System.out.println(list.toStringForward());
        System.out.println(list.toStringBackward());
    }
}