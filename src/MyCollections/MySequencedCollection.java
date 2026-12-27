package MyCollections;

public interface MySequencedCollection<E> extends MyCollection<E>{
    MySequencedCollection<E> reverse();
    void addFirst(E e);
    void addLast(E e);
    E getFirst();
    E getLast();
    E removeFirst();
    E removeLast();

}
