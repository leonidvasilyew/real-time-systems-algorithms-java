package ru.mirea.block6.pr27;

public class hashtab {
    private static class Entry {
        private final String key;
        private String value;
        private Entry next;

        private Entry(String key, String value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final Entry[] buckets = new Entry[10];

    public int hashtabHash(String key) {
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    public void hashtabInit() {
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = null;
        }
    }

    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        for (Entry entry = buckets[index]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        buckets[index] = new Entry(key, value, buckets[index]);
    }

    public String hashtabLookup(String key) {
        int index = hashtabHash(key);
        for (Entry entry = buckets[index]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        Entry previous = null;
        for (Entry entry = buckets[index]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = entry.next;
                } else {
                    previous.next = entry.next;
                }
                return true;
            }
            previous = entry;
        }
        return false;
    }
}
