package MyMap;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public class MyHashMap<K,V> implements MyMap<K,V> {
    private Node<K,V>[] table;
    private int size;
    private int capacity;


    MyHashMap() {
        capacity = 16;
    }

    MyHashMap(int capacity){
        this.capacity = capacity;
    }

    MyHashMap(MyMap<? extends K, ? extends V> map){

    }

    static int hash(Object key){
return (key == null) ? 0 : (key.hashCode()) ^ (key.hashCode() >>> 16);
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean containsKey(Object key) {
        int hash = hash(key);
        int index = hash % capacity;
        return index<size && index>=0 && table[index] != null;
    }

    @Override
    public boolean containsValue(Object value) {
        return false;
    }

    @Override
    public V get(Object key) {
        if (key == null) {
            throw new NullPointerException();
        }
        int hash = hash(key);
        int index = hash % capacity;
        if (index>=capacity || index<0 || table[index] == null) {
            return null;
        }
        Node<K,V> e = table[index];
        while(e.next != null) {
            if(e.key.equals(key)) {
                return e.value;
            }
            e = e.next;
        }
        return e.key.equals(key)?e.value:null;

    }

    @Override
    public V put(K key, V value) {
        if(key==null) {
            throw new NullPointerException();
        }
        if(size == capacity){
            capacity += capacity/2;
            table = Arrays.copyOf(table, capacity);
        }
        int hash = hash(key);
        int index = hash % capacity;

        Node <K,V> e = table[index];
        if (e==null){
            e = new Node<>(key,value);
            table[index] = e;
            size++;
            return e.value;
        }

        while(e.next != null) {
            if(e.key.equals(key)) {
                e.value = value;
                return e.value;
            }
            e=e.next;
        }
        if(e.key.equals(key)){
            e.value = value;
            return e.value;
        }
        e.next = new Node<>(key,value);
        size++;
        return e.next.value;
    }

    @Override
    public V remove(Object key) {
        return null;
    }

    @Override
    public void clear() {
        table = null;
        size = 0;
    }

    @Override
    public Set<K> keySet() {
        return Set.of();
    }

    @Override
    public Collection<V> values() {
        return List.of();
    }

    @Override
    public Set<Entry<K,V>> entrySet() {
        return Set.of();
    }

    @Override
    public void putAll(MyMap<? extends K,? extends V> map) {

    }

    private static class Node<K,V> implements MyMap.Entry<K,V> {

        K key;
        V value;
        Node<K,V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
            next = null;
        }

        @Override
        public K getKey() {
            return key;
        }

        @Override
        public V getValue() {
            return value;
        }

        @Override
        public V setValue(V value) {
            V old = this.value;
            this.value = value;
            return old;
        }
    }
}
