package ru.moon.spring.mycollection;

//import jdk.internal.util.ArraysSupport;

import java.util.*;
import java.util.function.Consumer;

public class MyArrayList<T> implements List<T>, Iterable<T> {

    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {

        List<Integer> list = new ArrayList<>(15);
        list.add(1);
        list.add(3);
        list.add(5);
        list.add(0, 10);
        System.out.println(list.get(3));

        MyArrayList<Integer> myList = new MyArrayList<>();
        for (int i = 0; i < 25; i++) {
            myList.add(i);
        }
        myList.add(1, null);
        myList.remove(20);

        myList.remove(2);
        myList.remove(10);
        myList.remove(15);

        System.out.println(myList);
        myList.set(5, 999);
        myList.set(20, 999);
        System.out.println(myList.indexOf(999));
        System.out.println(myList.lastIndexOf(999));
//        myList.add(2, 999);
        System.out.println(myList);
    }

    private Object[] elements;

    private int size;

    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList(){
        elements = new Object[DEFAULT_CAPACITY];
    }

    public MyArrayList(int capacity){
        elements = new Object[capacity];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }


    @Override
    public T[] toArray() {
        return (T[])Arrays.copyOf(elements, size);
    }

    @Override
    public boolean add(T o) {
        ensureCapacity();
        elements[size++] = o;
        return true;
    }

    private void ensureCapacity(){
        if(size <= elements.length) {
            int oldCapacity = elements.length;
            int newCapacity = newLength(oldCapacity);
            Object[] obj = new Object[newCapacity];
            System.arraycopy(elements, 0, obj, 0, size);
            elements = obj;
        }
    }

    private int newLength(int nowCapacity){
        int newLength = nowCapacity << 1;
        if(newLength > 0)
            return newLength;
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean remove(Object o) {
        int indexObject = indexOf(o);
        if(indexObject >= 0) {
            System.arraycopy
                    (elements, indexObject + 1,
                            elements, indexObject,
                            size - indexObject - 1);
            elements[--size] = null;
            return true;
        }
        return false;
    }

    @Override
    public boolean addAll(Collection c) {
        ensureCapacity();

        return false;
    }

    @Override
    public boolean addAll(int index, Collection c) {
        return false;
    }

    @Override
    public void clear() {
        final Object[] arr = elements;
        for (int to = size, i = size = 0;i < to; i++) {
            arr[i] = null;
        }
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return (T)elements[index];
    }

    @Override
    public T set(int index, T element) {
        checkIndex(index);
        T o = (T)elements[index];
        elements[index] = element;
        return o;
    }

    @Override
    public void add(int index, T element) {
        ensureCapacity();
        System.arraycopy(elements, index, elements, index + 1, size-index);
        elements[index] = element;
        size++;
    }

    @Override
    public T remove(int index) {
        checkIndex(index);
        T removeObj = (T) elements[index];
        System.arraycopy(elements, index + 1, elements, index, size-index-1);
        elements[--size] = null;
        return removeObj;
    }

    private void checkIndex(int index){
        if(index > size - 1) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override
    public int indexOf(Object o) {
        if(o == null) {
            for (int i = 0; i < size; i++) {
                if (elements[i] == null) {
                    return i;
                }
            }
        } else {
            for (int i = 0; i < size; i++) {
                if (elements[i].equals(o)) {
                    return i;
                }
            }
        }

        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        if(o == null) {
            for (int i = size - 1; i >= 0; i--) {
                if (elements[i] == null) {
                    return i;
                }
            }
        } else {
            for (int i = size - 1; i >= 0; i--) {
                if (o.equals(elements[i])) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override
    public ListIterator listIterator() {
        return null;
    }

    @Override
    public ListIterator listIterator(int index) {
        return null;
    }

    @Override
    public List subList(int fromIndex, int toIndex) {
        //return List.of();
        return new ArrayList();
    }

    @Override
    public boolean retainAll(Collection c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection c) {
        return false;
    }

    @Override
    public boolean containsAll(Collection c) {
        return false;
    }

    @Override
    public T[] toArray(Object[] a) {
        return (T[]) Arrays.copyOf(a, size);
    }

    @Override
    public String toString() {
        if(size == 0)
            return "[]";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        for (int i = 0; i < size; i++) {
            stringBuilder.append(elements[i]);
            if(i < size -1){
                stringBuilder.append(", ");
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public Iterator<T> iterator(){
        return new MyArrayListIterator();
    }


    private class MyArrayListIterator implements Iterator<T> {

        int nextEl; // индекс следующего элемента, который будет возращён
        int lastEl = -1; // индекс последнего возращенного элемента

        private MyArrayListIterator(){
        }

        @Override
        public boolean hasNext() {
            return nextEl < size;
        }

        @Override
        public T next() {
            if(nextEl >= size){
                throw new NoSuchElementException();
            }
            int i = nextEl;
            nextEl++;
            return (T) elements[lastEl = i];
        }

        @Override
        public void remove() {
            if(lastEl == -1)
                throw new RuntimeException();
            try {
                MyArrayList.this.remove(lastEl);
                nextEl = lastEl;
                lastEl = -1;
            }catch(IndexOutOfBoundsException e){
                throw new IndexOutOfBoundsException();
            }

        }

        @Override
        public void forEachRemaining(Consumer<? super T> action) {
            Iterator.super.forEachRemaining(action);
        }


    }
}
