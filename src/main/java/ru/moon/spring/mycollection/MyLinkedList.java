package ru.moon.spring.mycollection;

import java.util.*;
import java.util.function.Consumer;

public class MyLinkedList<T> implements Iterable<T>, Deque<T> {

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < 10; i++) {
            list.add(i);
        }
//        list.remove();
        list.add(2);
        System.out.println(list);
//        list.removeLastOccurrence(2);
        list.remove(2);
        System.out.println(list);
        System.out.println("------------------------------------------------");
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        //arrayDeque.

//        list.add(1);
//        ListIterator<Integer> iterator = list.listIterator();
//        System.out.println(list);
//        iterator.next();
//        iterator.remove();
//        System.out.println(list);
        //list.removeFirst();
//        list.addFirst(null);
//        System.out.println(list);
        MyLinkedList<Integer> myLinkedList = new MyLinkedList<>();
        myLinkedList.addFirst(1);
        myLinkedList.addFirst(5);
        myLinkedList.addLast(999);
        myLinkedList.addFirst(22);
        myLinkedList.addFirst(null);
        myLinkedList.addFirst(7);
        myLinkedList.addLast(10);
        myLinkedList.addLast(11);
        myLinkedList.addLast(12);
        System.out.println(myLinkedList);
//        MyLinkedList<Integer> myLinkedList1 =  new MyLinkedList<>();
////        System.out.println(myLinkedList.size);
//        myLinkedList1.addFirst(1);
//        myLinkedList1.addFirst(2);
//        System.out.println(myLinkedList1);
        myLinkedList.removeFirstOccurrence(12);
        System.out.println(myLinkedList);


//        MyLinkedList<Integer> myLinkedList1 = new MyLinkedList<>();
//        myLinkedList1.addFirst(1);
//        myLinkedList1.addFirst(2);
//        myLinkedList1.addFirst(3);
//        myLinkedList1.addFirst(4);
//        myLinkedList1.addFirst(5);
//        System.out.println(myLinkedList1);
//        Iterator<Integer> it = myLinkedList1.iterator();
//        it.next();
//        it.next();
//        it.next();
//        it.next();
//        it.next();
//        it.next();
//        it.remove();
//        System.out.println(myLinkedList1);


//        for(Integer i : myLinkedList1){
//            System.out.print(i + ", ");
//        }
    }

    private Node<T> first; // указывает на первый элемент списка
    private Node<T> last; // указывает на последний элемент списка
    private int size;


    public MyLinkedList(){}

    public int size(){
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(T e){
        Node<T> oldFirst = first;
        Node<T> newFirst = new Node<>(null, e, oldFirst);
        first = newFirst;
        if(oldFirst == null){
            last = newFirst;
        }
        else{
            oldFirst.prev = newFirst;
        }
        size++;
    }

    public void addLast(T e){
        Node<T> oldLast = last;
        Node<T> newLast = new Node<>(oldLast, e, null);
        last = newLast;
        if(oldLast == null){
            first = newLast;
        }
        else{
            oldLast.next = newLast;
        }
        size++;
    }

    @Override
    public boolean offerFirst(T e) {
        Node<T> oldFirst = first;
        Node<T> newNode = new Node<>(null, e, oldFirst);
        first = newNode;
        if(oldFirst != null){
            oldFirst.prev = newNode;
        }
        else{
            last = newNode;
        }
        size++;
        return true;
    }

    @Override
    public boolean offerLast(T e) {
        Node<T> oldLast = last;
        Node<T> newNode = new Node<>(oldLast, e, null);
        last = newNode;
        if(oldLast == null){
            first = newNode;
        }
        else{
            oldLast.next = last;
        }
        size++;
        return true;
    }

    public T removeFirst(){
        if(first != null) {
            T value = first.value;
            Node<T> node = first.next;
            first = node;
            if (node != null){
                node.prev = null;
            }
            else {
                last = null;
            }
            size--;
            return value;
        }
        else{
            throw new NoSuchElementException();
        }
    }

    public T removeLast(){
        if(last != null){
            T value = last.value;
            Node<T> node = last.prev;
            last = node;
            if(node != null){
                node.next = null;
            }
            else{
                first = null;
            }
            size--;
            return value;
        }
        else{
            throw new NoSuchElementException();
        }
    }

    @Override
    public T pollFirst() {
        if(first != null){
            T value = first.value;
            Node<T> node = first.next;
            first = node;
            if(node != null){
                node.prev = null;
            }
            else{
                last = null;
            }
            size--;
            return value;
        }
        return null;

    }

    @Override
    public T pollLast() {
        if(last != null){
            T value = last.value;
            Node<T> node = last.prev;
            last = node;
            if(node != null){
                node.next = null;
            }
            else{
                first = null;
            }
            size--;
            return value;
        }
        return null;

    }

    @Override
    public T getFirst() {
        if(first != null)
            return first.value;
        throw new NoSuchElementException();
    }

    @Override
    public T getLast() {
        if(last != null){
            return last.value;
        }
        throw new NoSuchElementException();
    }

    @Override
    public T peekFirst() {
        if(first != null){
            return first.value;
        }
        return null;
    }

    @Override
    public T peekLast() {
        if(last != null){
            return last.value;
        }
        return null;
    }

    @Override
    public boolean removeFirstOccurrence(Object o) {
        Node<T> node = first;
        if(o == null){
            while(node != null){
                if(o == node.value) {
                    return removeNode(node);
                }
                node = node.next;
            }
        }
        else{
            while(node != null){
                if(o.equals(node.value)){
                    return removeNode(node);
                }
                node = node.next;
            }
        }
        return false;
    }

    @Override
    public boolean removeLastOccurrence(Object o) {
        Node<T> node = last;
        if(o == null){
            while(node != null){
                if(o == node.value) {
                    return removeNode(node);
                }
                node = node.prev;
            }
        }
        else{
            while(node != null){
                if(o.equals(node.value)){
                    return removeNode(node);
                }
                node = node.prev;
            }
        }
        return false;
    }

    private boolean removeNode(Node<T> node){
        Node<T> nodePrev = node.prev;
        if(node.prev == null){
            first = node.next;
        } else{
            node.prev.next = node.next;
            node.prev = null;
        }
        if(node.next == null){
            last = nodePrev;
        } else{
            node.next.prev = nodePrev;
            node.next = null;
        }
        node.value = null;
        size--;
        return true;

    }

    @Override
    public boolean add(T e) {
        Node<T> node = new Node<>(null, e, null);
        Node<T> oldNode = last;
        last = node;
        if(oldNode != null){
            oldNode.next = node;
            last.prev = oldNode;
        }
        else{
            first = last;
        }
        size++;
        return true;
    }
//queue method - добавляет в конец списка
    @Override
    public boolean offer(T e) {
        Node<T> oldLast = last;
        Node<T> newLast = new Node<T>(last, e, null);
        last = newLast;
        if(oldLast == null){
            first = newLast;
        }
        else{
            oldLast.next = last;
        }
        size++;
        return true;
    }

    @Override
    public T remove() {
        if(first != null){
            T value = first.value;
            Node<T> node = first.next;
            first = node;
            if(node != null){
                node.prev = null;
            }
            else{
                last = null;
            }
            size--;
            return value;
        }
        throw new NoSuchElementException();
    }
// queue method
    @Override
    public T poll() {
        if(first != null){
            Node<T> node = first.next;
            T value = first.value;
            first = node;
            if(node != null){
                first.prev = null;
            }
            else{
                last = null;
            }
            size--;
            return value;
        }
        else{
            return null;
        }
    }

    @Override
    public T element() {
        if(first != null){
            return first.value;
        }
        throw new NoSuchElementException();
    }
//stack method peek
    @Override
    public T peek() {
        if(first == null) {
            return null;
        }
        else{
            return first.value;
        }
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return false;
    }

    @Override
    public void clear() {
        for(Node<T> node = first; node != null;){
            Node<T> next = node.next;
            node.next = null;
            node.value = null;
            node.prev = null;
            node= next;
        }
        first = last = null;
        size = 0;
    }
//stack method push - добавить в начало
    @Override
    public void push(T e) {
        Node<T> oldFirst = first;
        Node<T> node = new Node<>(null, e, first);
        first = node;
        if(oldFirst != null) {
            oldFirst.prev = node;
        }
        else{
            last = node;
        }
        size++;
    }
//stack method pop - удаляет и возвращает первый элемент
    @Override
    public T pop() {
        if(first != null){
            Node<T> node = first.next;
            T value = first.value;
            first = node;
            if(node != null){
                node.prev = null;
            }
            else{
                last = null;
            }
            size--;
            return value;
        }
        else {
            throw new NoSuchElementException();
        }
    }

    @Override
    public boolean remove(Object o) {
        Node<T> node = first;
        if(o == null){
            while(node != null){
                if(node.value == o)
                    return removeNode2(node);
                node = node.next;
            }
        }
        else{
            while(node != null){
                if(node.value.equals(o))
                    return removeNode2(node);
                node = node.next;
            }
        }
        return false;
    }

    private boolean removeNode2(Node<T> node){
        Node<T> nodePrev = node.prev;

        if(nodePrev == null){
            first = node.next;
        }else{
            node.prev.next = node.next;
            node.prev = null;
        }
        if(node.next == null){
            last = nodePrev;
        }
        else{
            node.next.prev = nodePrev;
            node.next = null;
        }
        node.value = null;
        size--;
        return true;
    }

    @Override
    public boolean contains(Object o) {
        return containsMy((T) o);
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return false;
    }


    public T get(int index){
        Node<T> node = first;
        int count = 0;
        if(index <= size / 2){
            while(node != null){
                if(count == index){
                    return node.value;
                }
                node = node.next;
                count++;

            }
        }
        else{
            node = last;
            count = size - 1;
            while(node != null){
                if (count == index) {
                    return node.value;
                }
                node = node.prev;
                count--;
            }
        }
        throw new IndexOutOfBoundsException();
    }

    private boolean addFirstOrLastIndex(int index, T e){
        if(first == null || index == 0) {
            addFirst(e);
            return true;
        }
        if(size == index) {
            addLast(e);
            return true;
        }
        return false;
    }

    public void add(int index, T e){
        if(index < 0 || index > size){
            throw new IndexOutOfBoundsException();
        }

        if(addFirstOrLastIndex(index, e)){
            return;
        }

        int count = 0;
        Node<T> node = first;

        while(node != null){
            if(count == index){
                Node<T> newNode = new Node<>(node.prev, e, node);
                node.prev.next = newNode;
                node.prev = newNode;
                size++;
                return;
            }
            node = node.next;
            count++;
        }

    }

    private boolean removeFirstOrLastIndex(int index){
        if(index == 0 || first == null){
            removeFirst();
            return true;
        }
        if((index+1) == size){
            removeLast();
            return true;
        }
        return false;
    }

    public void remove(int index){
        if(index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        if(removeFirstOrLastIndex(index))
            return;

        int count = 1;
        Node<T> node = first.next;

        while(node != null){
            if(count == index){
                node.prev.next = node.next;
                node.next.prev = node.prev;
                size--;
                return;
            }
            node = node.next;
            count++;
        }
    }

    private boolean containsMy(T e){
        return indexOf(e) >= 0;
    }

    public int indexOf(T e){
        int count = 0;
        Node<T> node = first;
        if(e == null){
            while(node != null){
                if(node.value == null){
                    return count;
                }
                count++;
                node = node.next;
            }
        }else{
            while (node != null){
                if(e.equals(node.value)){
                    return count;
                }
                count++;
                node = node.next;
            }
        }
        return -1;
    }

    public void reverse(){
        if(first == null){
            return;
        }
        Node<T> f = first;
        Node<T> node;
        while(f != null){
            node = f.next;
            f.next = f.prev;
            f.prev = node;

            f = node;
        }
        node = this.first;
        this.first = last;
        this.last = node;
    }

    @Override
    public Iterator<T> iterator() {
        return new MyLinkedListIterator();
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T1> T1[] toArray(T1[] a) {
        return null;
    }

    @Override
    public Iterator<T> descendingIterator() {
        return null;
    }

    private class MyLinkedListIterator implements Iterator<T> {

        Node<T> nextEl;
        Node<T> lastReturned;
        int nextIndex;

        MyLinkedListIterator(){
            nextEl = first;
        }

        @Override
        public boolean hasNext() {
            return nextIndex < size;
        }

        @Override
        public T next() {
            if(!hasNext()){
                throw new NoSuchElementException();
            }
            nextIndex++;
            lastReturned = nextEl;
            nextEl = nextEl.next;
            return lastReturned.value;
        }

        @Override
        public void remove() {
            if(lastReturned == null){
                throw new IllegalStateException();
            }
            MyLinkedList.this.remove(--nextIndex);
            lastReturned = null;
        }

        @Override
        public void forEachRemaining(Consumer action) {
            Iterator.super.forEachRemaining(action);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<T> node = first;
        while(node != null){
            sb.append(node.value);
            if(node.next != null) {
                sb.append(", ");
            }
            node = node.next;
        }
        sb.append("]");
        return sb.toString();
    }

    static class Node<T> {
        private Node<T> next; // ведёт в глубину (вперёд, к следующему элементу) ->
        private Node<T> prev; // ведёт назад (к предыдущему элементу).<-
        private T value;

        public Node(Node<T> prev, T value, Node<T> next) {
            this.next = next;
            this.prev = prev;
            this.value = value;
        }
    }
}
