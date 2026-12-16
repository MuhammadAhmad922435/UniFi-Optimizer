package Backend.Models;
public class HashMap<K, V> {
    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Entry<K, V>[] buckets;
    private int size;

    public HashMap(int capacity) {
        if(capacity <= 0){
        throw new IllegalArgumentException("Invalid capacity");
        }
        buckets = (Entry<K, V>[]) new Entry[capacity];
    }

    public HashMap() {
        this(16);
    }

    
    private int indexFor(K key) {
         if(key == null){
            throw new IllegalArgumentException("Invalid key");
        }
        return Math.floorMod(key.hashCode(), buckets.length);        
    }

   
    public void put(K key, V value) {
        if(value == null){
       throw new IllegalArgumentException("Invalid value");
        }   
        int index = indexFor(key);
        for (Entry<K, V> e = buckets[index]; e != null; e = e.next) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        }

        
        buckets[index] = new Entry<>(key, value, buckets[index]);
        size++;
    }

    
    public V get(K key) 
    {
        int index = indexFor(key);
        for (Entry<K, V> e = buckets[index]; e != null; e = e.next) {
            if (e.key.equals(key)) {
                return e.value;
            }
        }
        return null;
    }

    
    public void remove(K key) {
        int index = indexFor(key);
        Entry<K, V> prev = null;
        for (Entry<K, V> e = buckets[index]; e != null; prev = e, e = e.next) {
            if (e.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = e.next;   
                } else {
                    prev.next = e.next;        
                }
                size--;
                return;
            }
        }
    }

    public Object[] values() {
    Object[] result = new Object[size];
    int index = 0;

    for (int i = 0; i < buckets.length; i++) {
        Entry<K, V> curr = buckets[i];

        while (curr != null) {
            result[index] = curr.value;
            index++;
            curr = curr.next;
        }
    }

    return result;
}
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }
}