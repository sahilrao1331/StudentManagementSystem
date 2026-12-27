package MyCollections;

public interface MyList<E> extends MySequencedCollection<E>{

    E get(int index);
    E set(int index, E e);
    void add(int index, E e);
    E remove(int index);
    int indexOf(E e);
    int lastIndexOf(E e);

}
