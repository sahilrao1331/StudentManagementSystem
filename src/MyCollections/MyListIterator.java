package MyCollections;

public interface MyListIterator<E> extends MyIterator<E>{
    boolean hasPrevious();
    E previous();
    int nextIndex();
    int previousIndex();
    void set(E e);
    void add(E e);
}
