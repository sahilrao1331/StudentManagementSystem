package MyMap;
import java.util.*;
public class MyHashMap<K,V> implements MyMap<K,V> {
   private static final int DEFAULT_INITIAL_CAPACITY = 16;
   private Node<K,V>[] table = null;
   private int size;
   private int capacity;
   private final static double DEFAULT_LOAD_FACTOR = 0.75;
   private int threshold;
   private double loadFactor = DEFAULT_LOAD_FACTOR;

   MyHashMap()
   {
       this(DEFAULT_INITIAL_CAPACITY);
   }
   MyHashMap(int capacity){
       if(capacity < 0){
           throw new IllegalArgumentException();
       }
       if(capacity > DEFAULT_INITIAL_CAPACITY) {
           this.capacity = capacity;
       }
       else{
           this.capacity = DEFAULT_INITIAL_CAPACITY;
       }
       threshold = (int) (this.capacity * loadFactor);
   }
   MyHashMap(int capacity, double loadFactor){
       if(capacity < 0 || loadFactor<=0 || loadFactor>1){
           throw new IllegalArgumentException();
       }
       if(capacity > DEFAULT_INITIAL_CAPACITY){
           this.capacity = capacity;
       }
       else{
           this.capacity = DEFAULT_INITIAL_CAPACITY;
       }
       this.loadFactor = loadFactor;
       threshold = (int) (this.capacity * this.loadFactor);
   }
   @SuppressWarnings("unchecked")
   MyHashMap(MyMap<? extends K, ? extends V> map){
       if(map == null){
           throw new NullPointerException();
       }
       if(!map.isEmpty()) {
           Set<? extends Entry<? extends K, ? extends V>> set = map.entrySet();
           int expectedSize = set.size();
           capacity = Math.max(DEFAULT_INITIAL_CAPACITY, (int) Math.ceil(expectedSize / loadFactor));
           threshold = (int) (capacity * loadFactor);
           table = (Node<K,V>[]) new Node[capacity];
           for (Entry<? extends K, ? extends V> entry : set) {
               put(entry.getKey(), entry.getValue());
           }
       }
       else{
           capacity = DEFAULT_INITIAL_CAPACITY;
           threshold = (int) (capacity * loadFactor);
       }
   }
   @SuppressWarnings("unchecked")
   public V put(K key, V value) {
       if(key==null) {
           throw new NullPointerException();
       }
       if(table==null) {
           table = (Node<K, V>[]) new Node[capacity];
       }
       int hash = hash(key);
       int index = Math.floorMod(hash, capacity);
       Node <K,V> node=table[index];
       while(node!=null)
       {
           if(node.key.equals(key)) {
               V old = node.value;
               node.value = value;
               return old;
           }
           node=node.next;
       }
       if(size>=threshold)
       {
           resize();
       }
       index = Math.floorMod(hash, capacity);
       node = table[index];

       if (node == null) {
           table[index] = new Node<>(key, value);
       } else {
           while (node.next != null) {
               node = node.next;
           }
           node.next = new Node<>(key, value);
       }
       size++;
       return value;
   }
   static int hash(Object key){
       return (key == null) ? 0 : (key.hashCode()) ^ (key.hashCode() >>> 16);
   }
   public int getCapacity() {
       return capacity;
   }
   @Override
   public int size() {
       return size;
   }
   @Override
   public boolean isEmpty() {
       return size==0;
   }
   @Override
   public boolean containsKey(Object key) {
       if (key == null)
           throw new NullPointerException();
       int hash = hash(key);
       int index = Math.floorMod(hash, capacity);
       if(table[index] == null){
           return false;
       }
       Node<K,V> node = table[index];
       while(node != null){
           if(node.key.equals(key)){
               return true;
           }
           node = node.next;
       }
       return false;
   }
   @Override
   public boolean containsValue(Object value) {
          for(int i=0;i<getCapacity();i++){
              Node<K,V> node = table[i];
              while(node != null){
                  if(Objects.equals(node.value,value)){
                      return true;
                  }
                  node = node.next;
              }
          }
          return false;
   }
   @Override
   public V get(Object key) {
       if (key == null) {
           throw new NullPointerException();
       }
       int hash = hash(key);
       int index = Math.floorMod(hash, capacity);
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
   public V remove(Object key) {
       if (key == null) {
           throw new NullPointerException();
       }
       int hash = hash(key);
       int index = Math.floorMod(hash, capacity);
       if (index >= capacity || index < 0 || table[index] == null) {
           return null;
       }
       Node<K, V> current = table[index];
       Node<K, V> previous = null;
       while (current != null) {
           if (current.key.equals(key)) {
               if (previous == null) {
                   table[index] = current.next;
               } else {
                   previous.next = current.next;
               }
               size--;
               return current.value;
           }
           previous = current;
           current = current.next;
       }
       return null;
   }
   @Override
   public void clear() {
       Arrays.fill(table, null);
       size = 0;
   }
   @Override
   public Set<K> keySet() {
       Set<K> set = new HashSet<>();
       for(int i=0;i<capacity;i++){
           Node<K,V> node = table[i];
           while(node != null){
               set.add(node.key);
               node = node.next;
           }
       }
       return set;
   }
   @Override
   public Collection<V> values() {
       List<V> list = new ArrayList<>();
       for(int i=0;i<capacity;i++){
           Node<K,V> node = table[i];
           while(node != null){
               list.add(node.value);
               node = node.next;
           }
       }
       return list;
   }
   @Override
   public Set<Entry<K,V>> entrySet() {
       Set<Entry<K,V>> set = new HashSet<>();
       for(int i=0;i<capacity;i++){
           Node<K,V> node = table[i];
           while(node != null){
               set.add(node);
               node = node.next;
           }
       }
       return set;
   }
   @Override
   public void putAll(MyMap<? extends K,? extends V> map) {
       if(map == null){
           throw new NullPointerException();
       }
       if(this == map)
           return;
       Set<? extends Entry<? extends K, ? extends V>> set = map.entrySet();
       for(Entry<? extends K, ? extends V> entry : set){
           put(entry.getKey(), entry.getValue());
       }
   }
    @SuppressWarnings("unchecked")
    private void resize() {
        capacity *= 2;
        threshold = (int) (capacity * loadFactor);

        Node<K,V>[] oldTable = table;
        table = (Node<K,V>[]) new Node[capacity];

        for (Node<K,V> node : oldTable) {
            while (node != null) {
                Node<K,V> next = node.next;

                int index = hash(node.key) % capacity;

                node.next = table[index];
                table[index] = node;

                node = next;
            }
        }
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