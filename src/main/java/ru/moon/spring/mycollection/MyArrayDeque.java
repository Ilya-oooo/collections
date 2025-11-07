package ru.moon.spring.mycollection;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class MyArrayDeque<T> {


    private int first; // индекс первого элемента(начинаем с конца)
    private int last;  //индекс следующей свободной ячейки после последнего элемента(начинаем с начала)
    private Object[] elements;

    public MyArrayDeque(){
        elements = new Object[10];
    }
    public MyArrayDeque(int capacity){
        elements = new Object[capacity];
    }

    public int size(){
        return ((first > 0) || (first == last && elements[first] != null)) ? elements.length - first + last : last;
    }
    public void addFirst(T e){
        if(e == null)
            throw new NullPointerException();
        first = correctIndexMinus(first);
        elements[first] = e;
        checkCapacity();
    }

    public void addLast(T e){
        if(e == null)
            throw new NullPointerException();
        elements[last] = e;
        last = correctIndexPlus(last);
        checkCapacity();
    }

    public T removeFirst(){
        if(elements[first] == null){
            throw new NoSuchElementException();
        }

        T e = (T)elements[first];
        elements[first] = null;
        first = correctIndexPlus(first);
        return e;
    }

    private int correctIndexPlus
    /*
    yuuhhhhhhhhhhhhhhhhhhhhhhkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkr4555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555555
       котик написал
       */
    (int i) {

        return (++i >= elements.length) ? 0 : i;
    }

    public T removeLast(){
        int indexLastEl = correctIndexMinus(last);
        if(elements[indexLastEl] == null)
            throw new NoSuchElementException();
        T e = (T)elements[indexLastEl];
        elements[indexLastEl] = null;
        last = indexLastEl;
        return e;
    }

    public T getFirst(){
        if(elements[first] == null)
            throw new NoSuchElementException();
        T e = (T) elements[first];
        return e;
    }

    public T getLast(){
        int indexLastEl = (elements.length + last - 1) % elements.length;
        if(elements[indexLastEl] == null)
            throw new NoSuchElementException();
        T e = (T) elements[indexLastEl];
        return e;
    }

    public boolean offerFirst(T e){
        if(size() == Integer.MAX_VALUE)
            return false;
        if(e == null)
            throw new NullPointerException();
        first = correctIndexMinus(first);
        elements[first] = e;
        checkCapacity();
        return true;
    }

    public boolean offerLast(T e){
        if(size() == Integer.MAX_VALUE)
            return false;
        if(e == null)
            throw new NullPointerException();
        elements[last] = e;
        last = correctIndexPlus(last);
        checkCapacity();
        return true;
    }

    public T poolFirst(){
        T e = (T)elements[first];
        if(e != null){
            elements[first] = null;
            first = correctIndexPlus(first);
        }
        return e;
    }

    public T poolLast(){
        int indexLastEl = correctIndexMinus(last);
        T e = (T) elements[indexLastEl];
        if(e != null){
            elements[indexLastEl] = null;
            last = correctIndexMinus(last);
        }
        return e;
    }



    private int correctIndexMinus(int i){
        return (--i < 0) ? elements.length - 1 : i ;
    }

    public boolean isEmpty(){
        return size() == 0;
    }

    public void clear(){

    }



    private void checkCapacity(){
        if(size() >= elements.length){
            ensureCapacity();
        }
    }

        private void ensureCapacity() {
            Object[] array = new Object[newLength()];

            int index = elements.length - first;
            System.arraycopy(elements, first, array, array.length - elements.length + first, index);
            System.arraycopy(elements, 0, array, 0, last);
            first = array.length - elements.length + first;
            elements = array;


    //        int i = (first + elements.length) % array.length;
    //        do{
    //            array[i] = elements[i % elements.length];
    //        } while((i = (i + 1) % array.length) != last);
    //
    //        first = (elements.length + first) % array.length;
    //        elements = array;
        }

    private int newLength() {
        int capacity = elements.length << 1;
        if(capacity > 0)
            return capacity;
        return Integer.MAX_VALUE;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        System.out.println(Arrays.toString(elements));
        sb.append("[");

        if(size() > 0) {
            int i = first;
            sb.append(elements[i]);
            while((i = (i + 1) % elements.length) != last) {
                sb.append(", ").append(elements[i % elements.length]);
            }
        }

        sb.append("]");
        return sb.toString();
    }
}
