package MyMap;

import java.util.Collection;
import java.util.Set;

public interface MyMap<K,V> {
    int size();

    boolean isEmpty();

    boolean containsKey(Object key);

    boolean containsValue(Object value);

    V get(Object key);

    V put(K key, V value);

    V remove(Object key);

    void putAll(MyMap<? extends K, ? extends V> map);

    void clear();

    Set<K> keySet();

    Collection<V> values();

    Set<MyMap.Entry<K, V>> entrySet();



    interface Entry<K,V> {
        K getKey();

        V getValue();

        V setValue(V value);
    }

}
