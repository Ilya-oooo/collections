package ru.moon.spring;

import ru.moon.spring.mycollection.MyArrayDeque;

import java.util.ArrayDeque;
import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque1 = new ArrayDeque<>();
        deque1.addLast(2);
        deque1.addFirst(2);
        deque1.removeFirst();
        deque1.offerLast(2);
//        for (int i = 1; i <= 1000; i++) {
//            deque1.addFirst(i);
//        }
//        for (int i = 9000; i <= 10000; i++) {
//            deque1.addLast(i);
//        }
//        System.out.println(deque1);

        MyArrayDeque<Integer> deque = new MyArrayDeque<>();
        System.out.println(deque);
        deque.addFirst(2);
        deque.addFirst(3);
        deque.addFirst(4);
        deque.addFirst(5);
        deque.addLast(10);
        deque.addLast(11);
        deque.addLast(12);
        deque.addLast(13);
        deque.addLast(14);
        deque.addLast(15);
        deque.addLast(16);
        deque.addLast(17);
        System.out.println(deque);
        deque.removeFirst();
        deque.removeLast();
        deque.removeFirst();
        System.out.println(deque);
        deque.addLast(14);
        System.out.println(deque.getFirst());

        System.out.println(deque);
    }
}
