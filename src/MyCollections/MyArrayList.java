package MyCollections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Objects;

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
            capacity = initialCapacity;
        }
        else{
            throw new IllegalArgumentException();
        }
    }
    public MyArrayList(Collection<? extends E> c) {
        Object [] a = c.toArray();
       if((size=a.length)!=0) {
           capacity = size;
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
        checkInsertionIndex(index);
        if (size == capacity) {
            increaseCapacity();
        }
        System.arraycopy(elementData, index, elementData, index + 1, size - index);
        elementData[index] = e;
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
            if(Objects.equals(elementData[i], e)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(E e) {
        for(int i=size-1;i>=0;i--) {
            if(Objects.equals(elementData[i], e)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public MySequencedCollection<E> reverse() {
        MyArrayList<E> reversed = new MyArrayList<>(size);
        for (int i = size - 1; i >= 0; i--) {
            reversed.addLast(elementData(i));
        }
        return reversed;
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
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return remove(0);
    }

    @Override
    public E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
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
        return containsElement(e);
    }

    private boolean containsElement(Object element) {
        for(int i=0;i<size;i++) {
            if(Objects.equals(elementData[i], element)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean remove(E e) {
        for(int i=0;i<size;i++) {
           if(Objects.equals(elementData[i], e)) {
               remove(i);
               return true;
           }
        }
        return false;
    }

    @Override
    public boolean containsAll(MyCollection<?> c) {
        for (Object element : c.toArray()) {
            if (!containsElement(element)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(MyCollection<? extends E> c) {
        Object[] elements = c.toArray();
        if (elements.length == 0) {
            return false;
        }

        int minCapacity = size + elements.length;
        if (elementData == null || elementData.length < minCapacity) {
            int oldCapacity = elementData == null ? 0 : elementData.length;
            int newCapacity = Math.max(minCapacity, Math.max(DEFAULT_INITIAL_CAPACITY, oldCapacity + oldCapacity / 2));
            elementData = elementData == null
                    ? new Object[newCapacity]
                    : Arrays.copyOf(elementData, newCapacity);
        }
        capacity = elementData.length;
        System.arraycopy(elements, 0, elementData, size, elements.length);
        size = minCapacity;
        return true;
    }

    @Override
    public boolean removeAll(Collection<? extends E> c) {
        Objects.requireNonNull(c);
        boolean modified = false;
        for (int i = 0; i < size; ) {
            if (c.contains(elementData[i])) {
                remove(i);
                modified = true;
            } else {
                i++;
            }
        }
        return modified;
    }

    @Override
    public Object[] toArray() {
        return size == 0 ? new Object[0] : Arrays.copyOf(elementData, size);
    }

    @Override
    public <T> T[] toArray(T[] a) {
        if (a.length < size)
            // Make a new array of a's runtime type, but my contents:
            return (T[]) Arrays.copyOf(elementData, size, a.getClass());
        if (size > 0) {
            System.arraycopy(elementData, 0, a, 0, size);
        }
        if (a.length > size)
            a[size] = null;
        return a;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        Objects.requireNonNull(c);
        boolean modified = false;
        for (int i = 0; i < size; ) {
            if (!c.contains(elementData[i])) {
                remove(i);
                modified = true;
            } else {
                i++;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
       elementData = new Object[0];
       size = 0;
       capacity = 0;
    }

    @Override
    public MyIterator<E> iterator() {
        return new MyIterator<E>(){
            private int position=0;
            private int lastReturned=-1;

            @Override
            public boolean hasNext() {
                return position<size;
            }

            @Override
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                lastReturned = position;
                return elementData(position++);
            }

            @Override
            public void remove() {
                if (lastReturned < 0) {
                    throw new IllegalStateException();
                }
                MyArrayList.this.remove(lastReturned);
                position = lastReturned;
                lastReturned = -1;
            }
        };
    }

    public void increaseCapacity() {
        int newCapacity = Math.max(DEFAULT_INITIAL_CAPACITY, capacity + Math.max(1, capacity / 2));
        elementData = elementData == null
                ? new Object[newCapacity]
                : Arrays.copyOf(elementData, newCapacity);
        capacity = newCapacity;
    }

    public void ensureCapacity(int capacity)
    {
        if (this.capacity < capacity) {
            elementData = elementData == null
                    ? new Object[capacity]
                    : Arrays.copyOf(elementData, capacity);
            this.capacity = capacity;
        }
    }

    void checkIndexInRange(int index)
    {
        if(index>=size||index<0)
        {
            throw new IndexOutOfBoundsException();
        }
    }

    private void checkInsertionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
    }

    E elementData(int index)
    {
        return (E) elementData[index];
    }
}
