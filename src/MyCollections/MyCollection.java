package MyCollections;

import java.util.Collection;

public interface MyCollection<E> extends MyIterable<E>{

    int size();
    boolean isEmpty();
    boolean add(E e);
    boolean contains(E e);
    boolean remove(E e);
    boolean containsAll(MyCollection<?> c);
    boolean addAll(MyCollection<? extends E> c);
    boolean removeAll(Collection<? extends E> c);
    Object[] toArray();
    <T> T[] toArray(T[] t);
    boolean retainAll(Collection<?> c);
    void clear();

}
