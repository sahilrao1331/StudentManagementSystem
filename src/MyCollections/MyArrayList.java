package MyCollections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class MyArrayList<E> implements MyList<E>{
    Object[] elementData  ;
    private int size;
    private static final int DEFAULT_INITIAL_CAPACITY = 10;
    private int capacity;

    public MyArrayList()
    {
        elementData = null;
    }
    public MyArrayList(int initialCapacity) {
        if (initialCapacity == 0) {
            elementData = null;
        }else if (initialCapacity > 0) {
            elementData = new Object[initialCapacity];
        }
        else{
            throw new IllegalArgumentException();
        }
    }
    public MyArrayList(Collection<? extends E> c) {
        Object [] a = c.toArray();
       if((size=a.length)!=0) {
           if(c.getClass()!= ArrayList.class) {
               elementData = a;
           }
           else {
               elementData = Arrays.copyOf(a,size,Object[].class);
           }
       }
       else {
           elementData = null;
       }
    }

    @Override
    public E get(int index) {
        checkIndexInRange(index);
        return  elementData(index);
    }

    @Override
    public E set(int index, E e) {
        checkIndexInRange(index);
        E temp = elementData(index);
        elementData[index] = e;
        return temp;
    }

    @Override
    public void add(int index, E e) {
        checkIndexInRange(index);
        if(size==capacity )
            increaseCapacity();
        for(int i=index;i<size;i++) {
            E temp = elementData(i);
            elementData[i] = e;
            e = temp;
        }
        elementData[size] = e;
        size++;

    }

    @Override
    public E remove(int index) {
        checkIndexInRange(index);
        E temp = elementData(index);
        for(int i=index;i<size-1;i++) {
            elementData[i] = elementData(i+1);
        }
        elementData[size-1] = null;
        size--;
        return temp;
    }

    @Override
    public int indexOf(E e) {
        for(int i=0;i<size;i++) {
            if(elementData[i].equals(e)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(E e) {
        for(int i=size-1;i>=0;i--) {
            if(elementData[i].equals(e)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public MySequencedCollection<E> reverse() {
        return null;
    }

    @Override
    public void addFirst(E e) {
        add(0,e);
    }

    @Override
    public void addLast(E e) {
        add(size,e);
    }

    @Override
    public E getFirst() {
        if(size==0)
            return null;
        return elementData(0);
    }

    @Override
    public E getLast() {
        if(size==0)
            return null;
        return elementData(size-1);
    }

    @Override
    public E removeFirst() {
        return remove(0);
    }

    @Override
    public E removeLast() {
        return remove(size-1);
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
    public boolean add(E e) {
        if(size==capacity) {
            increaseCapacity();
        }
        elementData[size++] = e;
        return true;
    }

    @Override
    public boolean contains(E e) {
        for(int i=0;i<size;i++) {
            if(elementData[i].equals(e)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean remove(E e) {
        return false;
    }

    @Override
    public boolean containsAll(MyCollection<?> c) {
        return false;
    }

    @Override
    public boolean addAll(MyCollection<? extends E> c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection<? extends E> c) {
        return false;
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T> T[] toArray(T[] t) {
        return null;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return false;
    }

    @Override
    public void clear() {

    }

    @Override
    public MyIterator<E> iterator() {
        return null;
    }

    public void increaseCapacity() {
        if (capacity == 0) {
            capacity = DEFAULT_INITIAL_CAPACITY;
        } else {
            capacity += capacity / 2;
        }
        elementData = Arrays.copyOf(elementData, capacity);
    }

    public void ensureCapacity(int capacity)
    {
        if(this.capacity>=capacity) {
            return;
        }
        else{
            elementData = Arrays.copyOf(elementData,capacity);
        }
    }

    void checkIndexInRange(int index)
    {
        if(index>=size||index<0)
        {
            throw new IndexOutOfBoundsException();
        }
    }

    E elementData(int index)
    {
        return (E) elementData[index];
    }
}
